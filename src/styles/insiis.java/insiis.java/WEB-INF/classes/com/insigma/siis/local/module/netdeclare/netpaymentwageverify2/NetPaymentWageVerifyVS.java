/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netpaymentwageverify2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPaymentWageVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetPaymentWageVerifyDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetPaymentWageVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getPaymentWageInfo(String aac001, String aab001, String cae005) throws AppException {
/*  34 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/*  35 */     return bs.getPaymentWageInfo(aac001, aab001, cae005);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  39 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/*  40 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public void save() throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     NetPaymentWageVerifyDTO dto = new NetPaymentWageVerifyDTO();
/*  46 */     NetPaymentWageVerifyBS netbs = new NetPaymentWageVerifyBS();
/*  47 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  48 */     Long aaz002 = null;
/*     */     try {
/*  50 */       aaz002 = BusinessLogBS.initializeBusLog("A40007", "1");
/*  51 */     } catch (Exception e) {
/*  52 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  55 */     List<Object[]> list1 = getPaymentWageInfo("", "", "");
/*  56 */     for (int i = 0; i < list1.size() && 
/*  57 */       i != 101; i++) {
/*     */ 
/*     */       
/*  60 */       Object[] obj = list1.get(i);
/*     */       
/*  62 */       Long cae001 = Long.valueOf(obj[0].toString());
/*  63 */       dto.setAaz001(Long.valueOf(obj[6].toString()));
/*  64 */       dto.setAac001(Long.valueOf(obj[5].toString()));
/*  65 */       dto.setEac001(obj[4].toString());
/*  66 */       dto.setAac003(obj[7].toString());
/*  67 */       dto.setAac002(obj[8].toString());
/*  68 */       dto.setCae0005(obj[2].toString());
/*  69 */       String aic020_1 = obj[10].toString();
/*  70 */       dto.setAic020(Double.valueOf(aic020_1));
/*  71 */       dto.setAac040(0.0D);
/*  72 */       dto.setAaz002(aaz002);
/*  73 */       netbs.save2(dto);
/*     */ 
/*     */       
/*  76 */       NETAE10 net = (NETAE10)sess.get(NETAE10.class, cae001);
/*  77 */       net.setCAE006("5");
/*  78 */       net.setCAE009("瀹℃牳閫氳繃锛?);
/*  79 */       sess.update(net);
/*  80 */       sess.flush();
/*  81 */       NETAE11 ae11 = new NETAE11();
/*  82 */       ae11.setCae001(cae001);
/*  83 */       ae11.setCae006("5");
/*  84 */       ae11.setCae007(name);
/*  85 */       ae11.setCae008(HBUtil.getSysdate());
/*  86 */       sess.save(ae11);
/*  87 */       sess.flush();
/*     */     } 
/*     */ 
/*     */     
/*  91 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  96 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveFail(NetPaymentWageVerifyDTO dto) throws AppException {
/* 101 */     NetPaymentWageVerifyBS bs = new NetPaymentWageVerifyBS();
/* 102 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netpaymentwageverify2\NetPaymentWageVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
