/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PrintDeferredPaperDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PrintDeferredPaperDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Db07;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Db08;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class PrintDeferredPaperBS
/*     */   implements IEvent
/*     */ {
/*     */   private PrintDeferredPaperDTO dto;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long eaz123;
/*  33 */     Db07 db07 = new Db07();
/*  34 */     BeanUtil.propertyCopy(this.dto, db07);
/*  35 */     db07.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  36 */     SysCal s = new SysCal();
/*     */     
/*  38 */     db07.setAae036(s.getSysdate());
/*  39 */     db07.setAae100("1");
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     Query query = sess.createQuery("select nvl(max(a.eaz123),0) from Db07 a");
/*  42 */     Long eaz123_max = Long.valueOf(query.list().get(0).toString());
/*  43 */     Long year = Long.valueOf(s.getOpym().toString().substring(0, 4));
/*     */     
/*  45 */     if (eaz123_max.longValue() == 0L) {
/*  46 */       eaz123 = Long.valueOf(year.longValue() * 1000000L + 1L);
/*     */     
/*     */     }
/*  49 */     else if (Long.valueOf(eaz123_max.toString().substring(0, 4)).equals(year)) {
/*  50 */       eaz123 = Long.valueOf(eaz123_max.longValue() + 1L);
/*     */     } else {
/*     */       
/*  53 */       eaz123 = Long.valueOf(year.longValue() * 1000000L + 1L);
/*     */     } 
/*     */     
/*  56 */     db07.setEaz123(eaz123);
/*  57 */     sess.save(db07);
/*  58 */     JSONArray jList = JSONArray.fromObject(this.dto.getGridData());
/*  59 */     for (int i = 0; i < jList.size(); i++) {
/*  60 */       JSONObject jObj = jList.getJSONObject(i);
/*  61 */       boolean checked = jObj.getBoolean("check");
/*  62 */       if (checked) {
/*     */         
/*  64 */         String aae140 = jObj.getString("aae140");
/*  65 */         String aaz312 = jObj.getString("aaz312");
/*  66 */         Double aaz313 = Double.valueOf(jObj.getDouble("aaz313"));
/*  67 */         Long eaz124 = Long.valueOf(HBUtil.getSequence("SQ_EAZ124"));
/*  68 */         Db08 db08 = new Db08();
/*  69 */         db08.setEaz124(eaz124);
/*  70 */         db08.setEaz123(eaz123);
/*     */         
/*  72 */         db08.setAae140(aae140);
/*  73 */         db08.setAaz312(aaz312);
/*  74 */         db08.setAaz313(aaz313);
/*  75 */         sess.save(db08);
/*     */       } 
/*     */     } 
/*  78 */     PrintManager.addBillPrint("YW01010042", "", "eaz123 " + eaz123, true, 1);
/*     */     
/*  80 */     return eaz123;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PrintDeferredPaperDetailsDTO> query(Long aaz001, Long aae002) throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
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
/* 111 */     StringBuffer sql = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     sql.append("select a.aae140 aae140, a.aae002 aae002, sum(a.aae020) aae020,sum(a.aae022) aae022 from Ad10 a where a.aaz001=" + 
/*     */         
/* 120 */         aaz001 + " and a.aae002=" + aae002 + " and a.ead136='0'" + 
/* 121 */         " and a.aae017='0' and a.aab033 in ('2','4')" + " group by a.aae140,a.aae002");
/* 122 */     List<PrintDeferredPaperDetailsDTO> list = new ArrayList<PrintDeferredPaperDetailsDTO>();
/* 123 */     CommonQueryBS query = new CommonQueryBS();
/* 124 */     query.setConnection(sess.connection());
/* 125 */     query.setQuerySQL(sql.toString());
/* 126 */     Vector<?> vector = query.query();
/* 127 */     Iterator<?> iterator = vector.iterator();
/* 128 */     if (iterator.hasNext()) {
/* 129 */       while (iterator.hasNext()) {
/* 130 */         HashMap tmp = (HashMap)iterator.next();
/* 131 */         PrintDeferredPaperDetailsDTO dto1 = new PrintDeferredPaperDetailsDTO();
/* 132 */         PrintDeferredPaperDetailsDTO dto2 = new PrintDeferredPaperDetailsDTO();
/* 133 */         dto1.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/* 134 */         dto1.setAae140(tmp.get("aae140").toString());
/* 135 */         dto1.setAaz312("AAE020");
/*     */         
/* 137 */         dto1.setAaz313(Double.valueOf(tmp.get("aae020").toString()));
/*     */         
/* 139 */         dto2.setAae002(Long.valueOf(tmp.get("aae002").toString()));
/* 140 */         dto2.setAae140(tmp.get("aae140").toString());
/* 141 */         dto2.setAaz312("AAE022");
/*     */         
/* 143 */         dto2.setAaz313(Double.valueOf(tmp.get("aae022").toString()));
/* 144 */         list.add(dto1);
/* 145 */         list.add(dto2);
/*     */       } 
/*     */     }
/* 148 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */   
/*     */   public PrintDeferredPaperDTO getDto() {
/* 159 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(PrintDeferredPaperDTO dto) {
/* 163 */     this.dto = dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\PrintDeferredPaperBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
