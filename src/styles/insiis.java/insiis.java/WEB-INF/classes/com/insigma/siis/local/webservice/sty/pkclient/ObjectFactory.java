/*     */ package WEB.com.insigma.siis.local.webservice.sty.pkclient;
/*     */ 
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetAccpetStuateForExtbatchno;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetAccpetStuateForExtbatchnoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetDownloadFileNotice;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetDownloadFileNoticeResponse;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetDownloadStuateForExtbatchno;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetDownloadStuateForExtbatchnoResponse;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetTradeStuateForExtbatchno;
/*     */ import com.insigma.siis.local.webservice.sty.pkclient.GetTradeStuateForExtbatchnoResponse;
/*     */ import javax.xml.bind.JAXBElement;
/*     */ import javax.xml.bind.annotation.XmlElementDecl;
/*     */ import javax.xml.bind.annotation.XmlRegistry;
/*     */ import javax.xml.namespace.QName;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @XmlRegistry
/*     */ public class ObjectFactory
/*     */ {
/*  27 */   private static final QName _GetAccpetStuateForExtbatchnoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "getAccpetStuateForExtbatchnoResponse");
/*  28 */   private static final QName _GetDownloadFileNoticeResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "getDownloadFileNoticeResponse");
/*  29 */   private static final QName _GetTradeStuateForExtbatchnoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "getTradeStuateForExtbatchnoResponse");
/*  30 */   private static final QName _GetTradeStuateForExtbatchno_QNAME = new QName("http://server.remotting.hundsun.com/", "getTradeStuateForExtbatchno");
/*  31 */   private static final QName _GetAccpetStuateForExtbatchno_QNAME = new QName("http://server.remotting.hundsun.com/", "getAccpetStuateForExtbatchno");
/*  32 */   private static final QName _GetDownloadStuateForExtbatchno_QNAME = new QName("http://server.remotting.hundsun.com/", "getDownloadStuateForExtbatchno");
/*  33 */   private static final QName _GetDownloadStuateForExtbatchnoResponse_QNAME = new QName("http://server.remotting.hundsun.com/", "getDownloadStuateForExtbatchnoResponse");
/*  34 */   private static final QName _GetDownloadFileNotice_QNAME = new QName("http://server.remotting.hundsun.com/", "getDownloadFileNotice");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetDownloadFileNoticeResponse createGetDownloadFileNoticeResponse() {
/*  48 */     return new GetDownloadFileNoticeResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetAccpetStuateForExtbatchnoResponse createGetAccpetStuateForExtbatchnoResponse() {
/*  56 */     return new GetAccpetStuateForExtbatchnoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetDownloadFileNotice createGetDownloadFileNotice() {
/*  64 */     return new GetDownloadFileNotice();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetTradeStuateForExtbatchnoResponse createGetTradeStuateForExtbatchnoResponse() {
/*  72 */     return new GetTradeStuateForExtbatchnoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetTradeStuateForExtbatchno createGetTradeStuateForExtbatchno() {
/*  80 */     return new GetTradeStuateForExtbatchno();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetDownloadStuateForExtbatchnoResponse createGetDownloadStuateForExtbatchnoResponse() {
/*  88 */     return new GetDownloadStuateForExtbatchnoResponse();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetDownloadStuateForExtbatchno createGetDownloadStuateForExtbatchno() {
/*  96 */     return new GetDownloadStuateForExtbatchno();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public GetAccpetStuateForExtbatchno createGetAccpetStuateForExtbatchno() {
/* 104 */     return new GetAccpetStuateForExtbatchno();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getAccpetStuateForExtbatchnoResponse")
/*     */   public JAXBElement<GetAccpetStuateForExtbatchnoResponse> createGetAccpetStuateForExtbatchnoResponse(GetAccpetStuateForExtbatchnoResponse value) {
/* 113 */     return new JAXBElement<GetAccpetStuateForExtbatchnoResponse>(_GetAccpetStuateForExtbatchnoResponse_QNAME, GetAccpetStuateForExtbatchnoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getDownloadFileNoticeResponse")
/*     */   public JAXBElement<GetDownloadFileNoticeResponse> createGetDownloadFileNoticeResponse(GetDownloadFileNoticeResponse value) {
/* 122 */     return new JAXBElement<GetDownloadFileNoticeResponse>(_GetDownloadFileNoticeResponse_QNAME, GetDownloadFileNoticeResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getTradeStuateForExtbatchnoResponse")
/*     */   public JAXBElement<GetTradeStuateForExtbatchnoResponse> createGetTradeStuateForExtbatchnoResponse(GetTradeStuateForExtbatchnoResponse value) {
/* 131 */     return new JAXBElement<GetTradeStuateForExtbatchnoResponse>(_GetTradeStuateForExtbatchnoResponse_QNAME, GetTradeStuateForExtbatchnoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getTradeStuateForExtbatchno")
/*     */   public JAXBElement<GetTradeStuateForExtbatchno> createGetTradeStuateForExtbatchno(GetTradeStuateForExtbatchno value) {
/* 140 */     return new JAXBElement<GetTradeStuateForExtbatchno>(_GetTradeStuateForExtbatchno_QNAME, GetTradeStuateForExtbatchno.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getAccpetStuateForExtbatchno")
/*     */   public JAXBElement<GetAccpetStuateForExtbatchno> createGetAccpetStuateForExtbatchno(GetAccpetStuateForExtbatchno value) {
/* 149 */     return new JAXBElement<GetAccpetStuateForExtbatchno>(_GetAccpetStuateForExtbatchno_QNAME, GetAccpetStuateForExtbatchno.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getDownloadStuateForExtbatchno")
/*     */   public JAXBElement<GetDownloadStuateForExtbatchno> createGetDownloadStuateForExtbatchno(GetDownloadStuateForExtbatchno value) {
/* 158 */     return new JAXBElement<GetDownloadStuateForExtbatchno>(_GetDownloadStuateForExtbatchno_QNAME, GetDownloadStuateForExtbatchno.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getDownloadStuateForExtbatchnoResponse")
/*     */   public JAXBElement<GetDownloadStuateForExtbatchnoResponse> createGetDownloadStuateForExtbatchnoResponse(GetDownloadStuateForExtbatchnoResponse value) {
/* 167 */     return new JAXBElement<GetDownloadStuateForExtbatchnoResponse>(_GetDownloadStuateForExtbatchnoResponse_QNAME, GetDownloadStuateForExtbatchnoResponse.class, null, value);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlElementDecl(namespace = "http://server.remotting.hundsun.com/", name = "getDownloadFileNotice")
/*     */   public JAXBElement<GetDownloadFileNotice> createGetDownloadFileNotice(GetDownloadFileNotice value) {
/* 176 */     return new JAXBElement<GetDownloadFileNotice>(_GetDownloadFileNotice_QNAME, GetDownloadFileNotice.class, null, value);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\webservice\sty\pkclient\ObjectFactory.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
