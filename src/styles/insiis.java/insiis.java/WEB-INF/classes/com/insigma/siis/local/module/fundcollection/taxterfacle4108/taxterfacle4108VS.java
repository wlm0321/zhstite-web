/*     */ package WEB.com.insigma.siis.local.module.fundcollection.taxterfacle4108;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab15;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.module.fundcollection.taxterfacle4108.taxterfacle4108DTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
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
/*     */ public class taxterfacle4108VS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long save(taxterfacle4108DTO dto) throws AppException {
/*  36 */     Long aaz002 = null;
/*     */     try {
/*  38 */       aaz002 = BusinessLogBS.initializeBusLog("A30010", "1");
/*  39 */     } catch (Exception e) {
/*  40 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*     */ 
/*     */     
/*  44 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/*  45 */     for (int i = 0; i < jList.size(); i++) {
/*  46 */       Long aaz308 = null;
/*     */       try {
/*  48 */         aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AB15");
/*  49 */       } catch (Exception e) {
/*  50 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */       } 
/*  52 */       HBSession sess = HBUtil.getHBSession();
/*  53 */       JSONObject jObj = jList.getJSONObject(i);
/*  54 */       boolean checked = jObj.getBoolean("check");
/*  55 */       if (checked) {
/*  56 */         Ab15 ab15 = new Ab15();
/*  57 */         ab15.setId(jObj.getLong("id"));
/*  58 */         ab15.setSbbm(jObj.getLong("aaz001"));
/*  59 */         ab15.setAae140(jObj.getString("aae140"));
/*  60 */         ab15.setTfyy(jObj.getString("tfyy"));
/*  61 */         ab15.setFkssqq(jObj.getString("fkssqq"));
/*  62 */         ab15.setFkssqz(jObj.getString("fkssqz"));
/*  63 */         ab15.setStjs(jObj.getDouble("ytjs"));
/*  64 */         ab15.setKhyhhh(jObj.getString("khyhhh"));
/*  65 */         ab15.setKhyh(jObj.getString("khyh"));
/*  66 */         ab15.setYhzh(jObj.getString("yhzh"));
/*  67 */         ab15.setYhkhm(jObj.getString("yhkhm"));
/*  68 */         ab15.setAaz308(aaz308);
/*  69 */         ab15.setAae036(HBUtil.getSysdate());
/*  70 */         ab15.setFlag(dto.getFalg());
/*  71 */         ab15.setAac013(dto.getAac013());
/*  72 */         sess.save(ab15);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/*  78 */     AuditManager.addAudit(aaz002);
/*  79 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Query queryAa50 = sess.createQuery("from Aa50 where aaz002=:aaz002");
/*  90 */     queryAa50.setLong("aaz002", aaz002.longValue());
/*  91 */     List<Aa50> aa50List = queryAa50.list();
/*  92 */     SysCal syscal = new SysCal();
/*  93 */     if (aa50List.size() > 0) {
/*  94 */       Query queryAb15 = sess.createQuery("from Ab15 where aaz308=:aaz308");
/*  95 */       queryAb15.setLong("aaz308", ((Aa50)aa50List.get(0)).getAaz308().longValue());
/*  96 */       List<Ab15> ab15List = queryAb15.list();
/*  97 */       if (ab15List.size() > 0) {
/*  98 */         for (int i = 0; i < ab15List.size(); i++) {
/*  99 */           Ab15 ab15 = ab15List.get(i);
/* 100 */           ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 101 */           FinancePayDTO fp = new FinancePayDTO();
/* 102 */           fp.setAaa121("A30010");
/* 103 */           fp.setAaz002(aaz002);
/* 104 */           fp.setAae002(syscal.getPyym());
/* 105 */           fp.setAae145("11");
/* 106 */           fp.setEad031(Double.valueOf(ab15.getStjs()));
/* 107 */           fp.setAaz001(Long.valueOf(ab15.getSbbm()));
/*     */           
/* 109 */           fp.setAac001(Long.valueOf(0L));
/* 110 */           fp.setAae008(ab15.getKhyhhh());
/* 111 */           fp.setAae009(ab15.getYhkhm());
/* 112 */           fp.setAae010(ab15.getYhzh());
/* 113 */           fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 114 */           FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/*     */ 
/*     */           
/* 117 */           FinancePayItemDTO item = new FinancePayItemDTO();
/* 118 */           item.setAaa157("201040");
/* 119 */           item.setEad018(Double.valueOf(((Ab15)ab15List.get(i)).getStjs()));
/* 120 */           fundList.add(item);
/*     */           
/* 122 */           StringBuffer sb = new StringBuffer();
/* 123 */           JSONObject jsonin = JSONObject.fromObject(fp);
/* 124 */           sb.append(jsonin.toString());
/* 125 */           sb.append(";");
/* 126 */           JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 127 */           sb.append(jsonarr.toString());
/* 128 */           sb.append(";");
/* 129 */           jsonin = JSONObject.fromObject(fpa);
/* 130 */           sb.append(jsonin.toString());
/*     */ 
/*     */           
/* 133 */           String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 134 */           JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 135 */           if (jsonobj.getInt("ri_ret") != 0) {
/* 136 */             throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */           }
/* 138 */           Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/* 139 */           ab15.setEad001(ead001);
/* 140 */           sess.update(ab15);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 145 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\taxterfacle4108\taxterfacle4108VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
