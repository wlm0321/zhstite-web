/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.careerSuspension;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ic30;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.business.oldage.bs.CareerSuspensionBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CareerSuspensionDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.careerSuspension.CareerSuspensionForm;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class CareerSuspensionVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CareerSuspensionDTO> seledai(String aab001) {
/*  26 */     return (new CareerSuspensionBS()).seledai(aab001);
/*     */   }
/*     */   public String seleYWQ(String date) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Long a = Long.valueOf(Long.parseLong(date));
/*  31 */     String date2 = "";
/*  32 */     if (a.longValue() % 10000L / 100L == 12L) {
/*  33 */       date2 = (new StringBuilder(String.valueOf(((a.longValue() / 10000L + 1L) * 100L + 1L) * 100L + a.longValue() % 100L))).toString();
/*     */     } else {
/*  35 */       date2 = (new StringBuilder(String.valueOf((a.longValue() / 100L + 1L) * 100L + a.longValue() % 100L))).toString();
/*  36 */     }  String hql = "from Ea04 where to_char(eaz067,'yyyyMMdd')<'" + date2 + "' and to_char(eaz067,'yyyyMMdd')>='" + date + "'";
/*  37 */     List<Ea04> li_ea04 = sess.createQuery(hql).list();
/*  38 */     if (li_ea04.size() == 0) {
/*  39 */       throw new AppException("鎮ㄨ緭鍏ョ殑鏃ユ湡鏈夎");
/*     */     }
/*  41 */     return (String)((Ea04)li_ea04.get(0)).getAae002();
/*     */   }
/*     */   public Object save(CareerSuspensionForm form) throws AppException {
/*  44 */     Long aaz002 = BusinessLogBS.initializeBusLog("A70575", "2");
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     JSONArray jList = JSONArray.fromObject(form.getGrid1Data());
/*  47 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  49 */       JSONObject jObj = jList.getJSONObject(i);
/*  50 */       boolean checked = jObj.getBoolean("isselect");
/*  51 */       if (checked) {
/*  52 */         Long aac001 = Long.valueOf(Long.parseLong(jObj.getString("aac001")));
/*  53 */         Long aaz159 = Long.valueOf(0L);
/*  54 */         Long aaz001 = Long.valueOf(0L);
/*  55 */         String hql = null;
/*  56 */         hql = "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='11'";
/*     */         
/*  58 */         Query query = sess.createQuery(hql);
/*  59 */         query.setLong("aac001", aac001.longValue());
/*  60 */         List<Ac60> Ac60List = query.list();
/*     */         
/*  62 */         if (!Ac60List.isEmpty()) {
/*     */           
/*  64 */           aaz159 = ((Ac60)Ac60List.get(0)).getAaz159();
/*  65 */           aaz001 = ((Ac60)Ac60List.get(0)).getAaz001();
/*     */         } 
/*     */         
/*  68 */         Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC30");
/*  69 */         Acd7 acd7 = new Acd7();
/*  70 */         acd7.setAaz308(aaz308);
/*  71 */         acd7.setAaz002(aaz002);
/*  72 */         acd7.setAae002((new SysCal()).getPyym());
/*  73 */         acd7.setAac001(aac001);
/*  74 */         acd7.setAaz159(aaz159);
/*  75 */         acd7.setAaz001(aaz001);
/*  76 */         acd7.setEae003("11");
/*  77 */         acd7.setEac059("1001");
/*  78 */         acd7.setEac060("100110");
/*  79 */         acd7.setEac061(Long.valueOf(Long.parseLong(jObj.getString("aae042"))));
/*  80 */         acd7.setAae013("杞満鍏充繚");
/*  81 */         sess.save(acd7);
/*     */         
/*  83 */         Ic30 ic30 = new Ic30();
/*  84 */         ic30.setAaz002(aaz002);
/*  85 */         ic30.setAaz308(aaz308);
/*  86 */         ic30.setAac001(aac001);
/*  87 */         ic30.setEac060("100110");
/*  88 */         ic30.setEac061(Long.valueOf(Long.parseLong(jObj.getString("aae042"))));
/*  89 */         ic30.setAae020(Double.valueOf(Double.parseDouble(jObj.getString("aae019"))));
/*  90 */         ic30.setAaz001(form.getAaz001f());
/*  91 */         ic30.setAae002((new SysCal()).getPyym());
/*  92 */         ic30.setAae013("杞満鍏充繚");
/*  93 */         sess.save(ic30);
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     AuditManager.addAudit(aaz002);
/*  98 */     return null;
/*     */   }
/*     */   public void audit(Long aaz002) throws AppException {
/* 101 */     CareerSuspensionBS cs = new CareerSuspensionBS();
/* 102 */     cs.audit(aaz002);
/* 103 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\careerSuspension\CareerSuspensionVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
