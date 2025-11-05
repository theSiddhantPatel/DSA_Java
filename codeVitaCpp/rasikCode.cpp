#include <iostream>
#include <vector>
#include <string>
#include <sstream>
#include <limits>

using namespace std;

class V {
    vector<int> w(int& a, int& b, const vector<int>& c, const string& d) {
        int e = b;
        int f = a;
        vector<int> g(f, 0);

        auto h = [&](int i) {
            int j = 0;
            for (int l = 0; l < b; ++l) {
                if (c[l] > i) ++j;
            }
            return j;
        };

        if (d == "right") {
            for (int i = 0; i < a; ++i) {
                int j = h(i);
                int k = a - 1 - i;
                if (k >= 0 && k < f) g[k] = j;
            }
        } else {
            for (int i = 0; i < a; ++i) {
                int j = h(i);
                if (i >= 0 && i < f) g[i] = j;
            }
        }

        a = e;
        b = f;
        return g;
    }

public:
    vector<int> x(int& y, int& z, const vector<int>& p, const string& q) {
        return w(y, z, p, q);
    }
};

class U {
    V v;

    void r() {
        ios::sync_with_stdio(false);
        cin.tie(nullptr);

        int m, n;
        if (!(cin >> m >> n)) return;
        cin.ignore(numeric_limits<streamsize>::max(), '\n');

        vector<int> s(n, 0);

        for (int t = 0; t < m; ++t) {
            string u;
            getline(cin, u);
            stringstream vv(u);
            for (int w = 0; w < n; ++w) {
                char x;
                if (!(vv >> x)) break;
                if (x == '*') ++s[w];
            }
        }

        int k;
        if (!(cin >> k)) return;
        cin.ignore(numeric_limits<streamsize>::max(), '\n');

        for (int y = 0; y < k; ++y) {
            string z;
            if (!getline(cin, z)) break;

            s = v.x(m, n, s, z);
        }

        A(m, n, s);
    }

    void A(int b, int c, const vector<int>& d) {
        for (int e = 0; e < b; ++e) {
            for (int f = 0; f < c; ++f) {
                int g = c - 1 - f;
                char h = (e >= b - d[g]) ? '*' : '.';
                if (f) cout << ' ';
                cout << h;
            }
            cout << '\n';
        }
    }

public:
    void s() {
        r();
    }
};

int main() {
    U o;
    o.s();
    return 0;
}