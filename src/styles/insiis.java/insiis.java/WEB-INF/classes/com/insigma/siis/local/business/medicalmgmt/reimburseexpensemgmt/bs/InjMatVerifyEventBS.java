/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.InjuryMaternityDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcib;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kcl8;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class InjMatVerifyEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private InjuryMaternityDTO imDTO;
/*     */   
/*     */   public List<?> queryInfo(InjuryMaternityDTO imDTO) throws AppException {
/*  43 */     StringBuffer sql = new StringBuffer();
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     sql.append("select a.aka130,e.eac001,e.aac003,a.akc021,d.aae044,a.aae030,a.ekz030,a.akb081,a.ekz027,a.elc007,a.aae011,a.aae036,s.opseno from Kcib a , Kb01 d,Ac01 e ,Operationaudit o,SbdsUserlog s,Ae02 n where o.opseno=s.opseno and o.seno=n.aaz002 and o.seno=a.aaz002 and a.aae016='0' and a.aaz107=d.aaz107 and a.aac001=e.aac001");
/*  46 */     if (!imDTO.getEac001().equals("")) {
/*  47 */       sql.append(" and e.eac001='" + imDTO.getEac001() + "'");
/*     */     }
/*  49 */     if (!imDTO.getAke010_str().equals("")) {
/*  50 */       Long ake010_str = DateUtil.strDateToNum(imDTO.getAke010_str());
/*  51 */       sql.append(" and to_number(to_char(a.aae036,'yyyyMMdd'))>='" + ake010_str + "'");
/*     */     } 
/*  53 */     if (!imDTO.getAac003().equals("")) {
/*  54 */       sql.append(" and trim(e.aac003)='" + imDTO.getAac003() + "'");
/*     */     }
/*  56 */     if (!imDTO.getAae135().equals("")) {
/*  57 */       sql.append(" and e.aae135='" + imDTO.getAae135() + "'");
/*     */     }
/*  59 */     if (!imDTO.getAke010_end().equals("")) {
/*  60 */       Long ake010_end = DateUtil.strDateToNum(imDTO.getAke010_end());
/*  61 */       sql.append(" and to_number(to_char(a.aae036,'yyyyMMdd'))<='" + ake010_end + "'");
/*     */     } 
/*  63 */     Query query = sess.createQuery(sql.toString());
/*  64 */     List<?> queryList = query.list();
/*  65 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(InjuryMaternityDTO imDTO) throws AppException {
/*  75 */     JSONArray jList = JSONArray.fromObject(imDTO.getGrid1Data());
/*  76 */     for (int i = 0; i < jList.size(); i++) {
/*  77 */       JSONObject jObj = jList.getJSONObject(i);
/*  78 */       boolean checked = jObj.getBoolean("check");
/*  79 */       if (checked) {
/*  80 */         HBSession sess = HBUtil.getHBSession();
/*  81 */         List<Kcib> kcibList = sess.createQuery("from Kcib where ekz027=:ekz027").setLong("ekz027", jObj.getLong("ekz027")).list();
/*  82 */         Kcib kcib = kcibList.get(0);
/*  83 */         Kcl8 kcl8 = new Kcl8();
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     return null;
/*     */   }
/*     */   
/*     */   public InjuryMaternityDTO getImDTO() {
/* 127 */     return this.imDTO;
/*     */   }
/*     */   
/*     */   public void setImDTO(InjuryMaternityDTO imDTO) {
/* 131 */     this.imDTO = imDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\InjMatVerifyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
