/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedRetireAccountDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Aca2;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Aca2Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedRetireAccountBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedRetireAccountDTO medAccountDto;
/*     */   private List<Aca2> aca2List;
/*     */   
/*     */   public Object save() throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     Aca2 aca2 = new Aca2();
/*  30 */     Aca2Id aca2id = new Aca2Id();
/*  31 */     aca2id.setAac001(this.medAccountDto.getAac001());
/*  32 */     aca2id.setAaz308(this.medAccountDto.getAaz308());
/*  33 */     aca2.setId(aca2id);
/*  34 */     aca2.setAaz001(this.medAccountDto.getAaz001());
/*  35 */     aca2.setAae041(this.medAccountDto.getAae041());
/*  36 */     aca2.setAae042(this.medAccountDto.getAae042());
/*  37 */     aca2.setAae180(this.medAccountDto.getAae180());
/*  38 */     aca2.setEae053(this.medAccountDto.getFlag());
/*  39 */     sess.save(aca2);
/*  40 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     Query aca2Query = sess.createQuery("from Aca2 a where a.id.aaz308=:aaz308");
/*  51 */     aca2Query.setLong("aaz308", aaz308.longValue());
/*  52 */     this.aca2List = aca2Query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  61 */     HBSession session = HBUtil.getHBSession();
/*  62 */     Connection conn = HBUtil.getHBSession().connection();
/*  63 */     for (int i = 0; i < this.aca2List.size(); i++) {
/*     */       try {
/*  65 */         session.flush();
/*  66 */         CallableStatement proc = conn.prepareCall("{ call SBP_FUNDCOLLECT.p_Retiree_Account(?,?,?,?,?,?,?,?) }");
/*  67 */         proc.setLong(1, ((Aca2)this.aca2List.get(i)).getId().getAac001().longValue());
/*  68 */         proc.setDouble(2, ((Aca2)this.aca2List.get(i)).getAae180().doubleValue());
/*  69 */         proc.setLong(3, ((Aca2)this.aca2List.get(i)).getAae041().longValue());
/*  70 */         proc.setLong(4, ((Aca2)this.aca2List.get(i)).getAae042().longValue());
/*  71 */         proc.setString(5, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  72 */         proc.setString(6, ((Aca2)this.aca2List.get(i)).getEae053());
/*  73 */         proc.registerOutParameter(7, 4);
/*  74 */         proc.registerOutParameter(8, 12);
/*  75 */         proc.execute();
/*  76 */         Integer retcode = Integer.valueOf(proc.getInt(7));
/*  77 */         String errmsg = proc.getString(8);
/*  78 */         if (retcode.intValue() != 0) {
/*  79 */           throw new AppException(errmsg);
/*     */         }
/*  81 */       } catch (Exception e) {
/*  82 */         if (e instanceof AppException) {
/*  83 */           throw (AppException)e;
/*     */         }
/*  85 */         throw new AppException("鍩烘湰鍖荤枟淇濋櫓鍖荤枟浜哄憳绫诲埆鍙樻洿澶辫触", e);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public MedRetireAccountDTO getMedAccountDto() {
/*  92 */     return this.medAccountDto;
/*     */   }
/*     */   public void setMedAccountDto(MedRetireAccountDTO medAccountDto) {
/*  95 */     this.medAccountDto = medAccountDto;
/*     */   }
/*     */   public List<Aca2> getAca2List() {
/*  98 */     return this.aca2List;
/*     */   }
/*     */   public void setAca2List(List<Aca2> aca2List) {
/* 101 */     this.aca2List = aca2List;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedRetireAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
