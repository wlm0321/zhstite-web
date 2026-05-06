import JSEncrypt from "jsencrypt/bin/jsencrypt";

// 密钥对生成 http://web.chacuo.net/netrsakeypair

const publicKey =
  "305c300d06092a864886f70d0101010500034b003048024100b4ba328b3080feb2f38a56850a02ba181ebb7a45a48b356bd1cd62f7db6df833bc7a9b308eb76dd4a9f5dfeb5817db966979960b73f888c42490afbac32e5a4b0203010001";

const privateKey =
  "MIIBVgIBADANBgkqhkiG9w0BAQEFAASCAUAwggE8AgEAAkEAtLoyizCA/rLzilaF\n" +
  "CgK6GB67ekWkizVr0c1i99tt+DO8epswjrdt1Kn13+tYF9uWaXmWC3P4iMQkkK+6\n" +
  "wy5aSwIDAQABAkEAqVGo+O7Aa9+MfBcDHZXgc6iXTL7ioemy0iTyi/Rw2w9JqV23\n" +
  "GYgm7OmsGb4JnB+jeGn4QTypz8rtMcCTIAVjAQIhAOWK7izQ8iFqfu4gywNWTehK\n" +
  "ByNaCEr94dvqLvzwJNdbAiEAyY7h0E+aIpmHnqFub0OqkTy1ygDRiBDzkwM9PnBe\n" +
  "69ECIQCuEfxqig2EX8FgDghGQJWWGUVufqEZVYyI+/+kGuylTwIhAITzP5Zle3lJ\n" +
  "JkEHoM25p5/nmM3nHk8PR2t4noQ6IRKRAiBc0ZO+x7Hne5qHT68SJNZkDi9L9Bpq\n" +
  "HLcfZrqdz57KHQ==";

// 加密
export function encrypt(txt: any) {
  const encryptor = new JSEncrypt();
  encryptor.setPublicKey(publicKey); // 设置公钥
  return encryptor.encrypt(txt); // 对需要加密的数据进行加密
}

// 解密
export function decrypt(txt: any) {
  const encryptor = new JSEncrypt();
  encryptor.setPrivateKey(privateKey);
  return encryptor.decrypt(txt);
}
