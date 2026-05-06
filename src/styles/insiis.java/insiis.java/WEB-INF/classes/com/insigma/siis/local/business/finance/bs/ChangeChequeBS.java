/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.bs.ChangeChequeDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad19;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class ChangeChequeBS
/*     */ {
/*     */   public List<ChangeChequeDTO> getChangeCheque(String eaz052, String eaz055, String eaz053) throws AppException {
/*  38 */     HBSession session = HBUtil.getHBSession();
/*  39 */     CommonQueryBS query = new CommonQueryBS();
/*  40 */     query.setConnection(session.connection());
/*  41 */     StringBuffer buff = new StringBuffer("Select a.Eaz050,a.Eaz051,a.Eaz052,a.Eaz053,a.Eaz054,a.Eaz055,a.Eaz056,a.Ead014,a.Aae010,a.Aae036,a.Eaz057,a.Ead028,a.Eaz110,Case a.Eaz110 When Null Then ''Else (Select b.eaz052 From Ad19 b Where b.eaz050 = a.eaz110) End As \"EAZ052_OLD\" From Ad19 a where a.eaz057 = '0' ");
/*     */ 
/*     */     
/*  44 */     if (eaz052 != null && !eaz052.equals("")) {
/*  45 */       buff.append(" and a.eaz052 = '" + eaz052 + "'");
/*     */     }
/*  47 */     if (eaz055 != null && !eaz055.equals("")) {
/*  48 */       buff.append(" and a.eaz055 = to_date(" + eaz055 + ",'yyyy-mm-dd')");
/*     */     }
/*  50 */     if (eaz053 != null && !eaz053.equals("")) {
/*  51 */       buff.append(" and a.eaz053 = '" + eaz053 + "'");
/*     */     }
/*  53 */     query.setQuerySQL(buff.toString());
/*  54 */     Vector<?> vector = query.query();
/*  55 */     Iterator<?> iterator = vector.iterator();
/*  56 */     List<ChangeChequeDTO> list = null;
/*  57 */     if (iterator.hasNext()) {
/*  58 */       list = new ArrayList<ChangeChequeDTO>();
/*  59 */       while (iterator.hasNext()) {
/*  60 */         ChangeChequeDTO dto = new ChangeChequeDTO();
/*  61 */         HashMap tmp = (HashMap)iterator.next();
/*  62 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  63 */         list.add(dto);
/*     */       } 
/*     */     } 
/*  66 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ChangeChequeDTO dto) throws AppException {
/*  76 */     HBSession session = HBUtil.getHBSession();
/*  77 */     String eaz050 = HBUtil.getSequence("SQ_EAZ050");
/*  78 */     Ad19 ad191 = new Ad19();
/*  79 */     CopyIgnoreProperty.copy(dto, ad191);
/*  80 */     ad191.setEaz110(dto.getEaz050());
/*  81 */     ad191.setEaz050(Long.valueOf(eaz050));
/*  82 */     ad191.setEaz052(dto.getEaz052_new());
/*  83 */     ad191.setAae010(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */     ad191.setAae036(new Date());
/*  85 */     ad191.setEaz057("0");
/*  86 */     session.save(ad191);
/*  87 */     Query query = session.createQuery("select a from Ad13 a where a.eaz050 =:eaz050");
/*  88 */     query.setLong("eaz050", dto.getEaz050().longValue());
/*  89 */     List<Ad13> list = query.list();
/*  90 */     if (list != null) {
/*  91 */       for (int i = 0; i < list.size(); i++) {
/*  92 */         ((Ad13)list.get(i)).setEaz050(Long.valueOf(eaz050));
/*  93 */         session.update(list.get(i));
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(ChangeChequeDTO dto) throws AppException {
/* 104 */     HBSession session = HBUtil.getHBSession();
/* 105 */     Ad19 ad19 = (Ad19)session.get(Ad19.class, dto.getEaz050());
/* 106 */     ad19.setEaz057("1");
/* 107 */     session.update(ad19);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\ChangeChequeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
