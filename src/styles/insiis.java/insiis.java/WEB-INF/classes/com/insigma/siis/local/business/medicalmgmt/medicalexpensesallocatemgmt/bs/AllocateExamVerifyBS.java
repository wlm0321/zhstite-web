/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.GetFinancialInterfaceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.GetFinancialInterfaceDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateExamDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kct3;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kct4;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class AllocateExamVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateExamDTO aedto) throws AppException {
/*  37 */     StringBuffer sql = new StringBuffer();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     sql.append("select a.aae016,b.akb020,b.aae044,a.eke087,a.eke090,a.eke088,a.eke089,a.aaz107,a.aae001,a.ekz036 from Kct4 a,Kb01 b where a.aaz107 = b.aaz107 and a.aae016='0'");
/*  40 */     if (aedto.getAae001() != null && !aedto.getAae001().equals("")) {
/*  41 */       sql.append(" and a.aae001 = " + aedto.getAae001());
/*     */     }
/*  43 */     if (aedto.getAke010bg() != null && !aedto.getAke010bg().equals("")) {
/*  44 */       Long ake010bg = DateUtil.strDateToNum1(aedto.getAke010bg());
/*  45 */       sql.append(" and a.aae030 = " + ake010bg);
/*     */     } 
/*  47 */     if (aedto.getAke010ed() != null && !aedto.getAke010ed().equals("")) {
/*  48 */       Long ake010ed = DateUtil.strDateToNum1(aedto.getAke010ed());
/*  49 */       sql.append(" and a.aae031 = " + ake010ed);
/*     */     } 
/*  51 */     if (aedto.getAaz107() != null && !aedto.getAaz107().equals("")) {
/*  52 */       sql.append(" and a.aaz107 = " + aedto.getAaz107());
/*     */     }
/*  54 */     Query query = sess.createQuery(sql.toString());
/*  55 */     List<?> queryList = query.list();
/*  56 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(AllocateExamDTO aedto) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     List<Kct4> kct4List = sess.createQuery("from Kct4 where ekz036=:ekz036").setLong("ekz036", aedto.getEkz036().longValue()).list();
/*  68 */     Kct4 kct4 = kct4List.get(0);
/*  69 */     Kct3 kct3 = new Kct3();
/*  70 */     if (aedto.getFlag().toString().equals("1")) {
/*  71 */       kct4.setAae016("1");
/*  72 */       if (aedto.getEke088_t() == null) {
/*  73 */         kct4.setEke092(aedto.getEke088());
/*     */       } else {
/*  75 */         kct4.setEke092(Double.valueOf(Arith.add(aedto.getEke088().doubleValue(), aedto.getEke088_t().doubleValue())));
/*     */       } 
/*  77 */       sess.update(kct4);
/*  78 */       CopyIgnoreProperty.copy(kct4, aedto);
/*  79 */       aedto.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  80 */       aedto.setAae015(HBUtil.getSysdate());
/*  81 */       GetFinancialInterfaceDTO gfidto = new GetFinancialInterfaceDTO();
/*  82 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, kct4.getAaz002());
/*  83 */       gfidto.setAaa121(ae02.getAaa121());
/*  84 */       gfidto.setAaz002(ae02.getAaz002());
/*  85 */       gfidto.setAae002(ae02.getAae002());
/*  86 */       gfidto.setAae011(kct4.getAae011());
/*  87 */       gfidto.setAae145("0");
/*  88 */       gfidto.setEad031(kct4.getEke092());
/*  89 */       gfidto.setAaz001(kct4.getAaz107());
/*  90 */       gfidto.setAaa157("201000");
/*  91 */       gfidto.setEad018(kct4.getEke092());
/*  92 */       String json = GetFinancialInterfaceBS.getFinancialInterface1(gfidto);
/*  93 */       JSONObject jObj = JSONObject.fromObject(json);
/*  94 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("-1")) {
/*  95 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
/*     */       }
/*  97 */       sess.flush();
/*  98 */       Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/*  99 */       aedto.setEad001(ead001);
/* 100 */       CopyIgnoreProperty.copy(aedto, kct3);
/* 101 */       sess.save(kct3);
/*     */     } else {
/*     */       
/* 104 */       kct4.setAae016("2");
/* 105 */       CopyIgnoreProperty.copy(kct4, kct3);
/* 106 */       sess.save(kct3);
/* 107 */       sess.delete(kct4);
/*     */     } 
/* 109 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateExamVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
