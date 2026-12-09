using System.Globalization;

namespace BaiTH2_1_26TH3914
{
    public partial class Form1 : Form
    {
        private readonly Color primaryColor = Color.FromArgb(0, 120, 180);

        public Form1()
        {
            InitializeComponent();
        }

        private void btnTinhTong_Click(object? sender, EventArgs e)
        {
            string textA = txtSoA.Text.Trim();
            string textB = txtSoB.Text.Trim();

            if (string.IsNullOrWhiteSpace(textA))
            {
                MessageBox.Show("Vui lòng nhập số thứ nhất.", "Thiếu dữ liệu",
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSoA.Focus();
                return;
            }

            if (string.IsNullOrWhiteSpace(textB))
            {
                MessageBox.Show("Vui lòng nhập số thứ hai.", "Thiếu dữ liệu",
                    MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSoB.Focus();
                return;
            }

            if (!TryParseNumber(textA, out double a))
            {
                MessageBox.Show("Số thứ nhất không hợp lệ. Vui lòng nhập một số.",
                    "Dữ liệu không hợp lệ", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSoA.Focus();
                txtSoA.SelectAll();
                return;
            }

            if (!TryParseNumber(textB, out double b))
            {
                MessageBox.Show("Số thứ hai không hợp lệ. Vui lòng nhập một số.",
                    "Dữ liệu không hợp lệ", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtSoB.Focus();
                txtSoB.SelectAll();
                return;
            }

            double tong = a + b;
            lblKetQua.Text = tong.ToString("G", CultureInfo.CurrentCulture);
            lblPhepTinh.Text = $"{a:G} + {b:G} = {tong:G}";
        }

        private static bool TryParseNumber(string input, out double value)
        {
            // Hỗ trợ cả dấu phẩy và dấu chấm thập phân.
            string normalized = input.Replace(',', '.');
            return double.TryParse(normalized, NumberStyles.Float,
                CultureInfo.InvariantCulture, out value)
                && !double.IsNaN(value)
                && !double.IsInfinity(value);
        }

        private void btnLamMoi_Click(object? sender, EventArgs e)
        {
            txtSoA.Clear();
            txtSoB.Clear();
            lblKetQua.Text = "Chưa có kết quả";
            lblPhepTinh.Text = "Nhập hai số rồi nhấn TÍNH TỔNG";
            txtSoA.Focus();
        }

        private void btnThoat_Click(object? sender, EventArgs e)
        {
            DialogResult result = MessageBox.Show(
                "Bạn có chắc chắn muốn thoát chương trình?",
                "Xác nhận thoát",
                MessageBoxButtons.YesNo,
                MessageBoxIcon.Question);

            if (result == DialogResult.Yes)
                Close();
        }

        private void txtSo_KeyDown(object? sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Enter)
            {
                btnTinhTong.PerformClick();
                e.SuppressKeyPress = true;
            }
        }
    }
}
