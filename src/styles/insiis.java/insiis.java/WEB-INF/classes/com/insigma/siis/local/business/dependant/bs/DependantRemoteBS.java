/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.DependantRemoteDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca4;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5;
/*     */ import com.insigma.siis.local.business.oldage.entity.Lca5Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ public class DependantRemoteBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   DependantRemoteDTO savedto1;
/*     */   List<DependantRemoteDTO> list_dto1;
/*     */   
/*     */   public List<DependantRemoteDTO> getList_dto1() {
/*  28 */     return this.list_dto1;
/*     */   }
/*     */   
/*     */   public void setList_dto1(List<DependantRemoteDTO> list_dto1) {
/*  32 */     this.list_dto1 = list_dto1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DependantRemoteDTO> findOldageInfo(Long aaz001, Long aae001) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     CommonQueryBS query = new CommonQueryBS();
/*  40 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/*  43 */     SysCal syscal = new SysCal();
/*     */     
/*  45 */     int temp_date = syscal.getPjym().intValue();
/*     */     
/*  47 */     StringBuffer sql = new StringBuffer(" select decode(aaz001,37402,'姘?||to_char(rownum),38213,'浼?||to_char(rownum),38214,'浜?||to_char(rownum)  ) row1 , aac001 , eae007,aaz001,aac001 , eac001, aae135,aac003,aae006 ,aac004 ,aae007 ,aaz159 ,eae003  from  ( select  a.aac001 aac001 , a.eae007 eae007 ,a.aaz001 aaz001 ,c.eac001 eac001,c.aac003 aac003 ,c.aae135 aae135 ,c.aac004 aac004,b.aae006 , b.aae007 , a.aaz159 aaz159 ,a.eae003 eae003 from ac60  a  ,ac80 b  ,ac01 c where  a.aae116 ='0'  and a.aac001=b.aac001 and  a.aac001=c.aac001    and a.aaz001= " + aaz001 + " and   c.aac001   not in  (select lca5.aac001 from Lca4 lca4,Lca5 lca5   where lca4.aaz308=lca5.aaz308 and lca4.aae001= " + aae001 + " and lca4.eae003 in ('90','91','92','93') ) order by c.eac001 )");
/*  48 */     query.setQuerySQL(sql.toString());
/*  49 */     System.out.println(sql);
/*  50 */     Vector<?> vector = query.query();
/*  51 */     Iterator<?> iterator = vector.iterator();
/*  52 */     List<DependantRemoteDTO> list1 = new ArrayList<DependantRemoteDTO>();
/*  53 */     while (iterator.hasNext()) {
/*  54 */       HashMap tmp = (HashMap)iterator.next();
/*  55 */       DependantRemoteDTO dto = new DependantRemoteDTO();
/*  56 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  57 */       list1.add(dto);
/*     */     } 
/*  59 */     return list1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public DependantRemoteDTO getSavedto1() {
/*  65 */     return this.savedto1;
/*     */   }
/*     */   
/*     */   public void setSavedto1(DependantRemoteDTO savedto1) {
/*  69 */     this.savedto1 = savedto1;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     Lca4 lca4 = new Lca4();
/*  85 */     CopyIgnoreProperty.copy(this.savedto1, lca4);
/*  86 */     sess.save(lca4);
/*     */     
/*  88 */     for (int i = 0; i < this.list_dto1.size(); i++) {
/*     */ 
/*     */       
/*  91 */       Lca5 lca5 = new Lca5();
/*  92 */       Lca5Id id = new Lca5Id();
/*  93 */       id.setAac001(((DependantRemoteDTO)this.list_dto1.get(i)).getAac001());
/*  94 */       id.setAaz308(this.savedto1.getAaz308());
/*  95 */       lca5.setAaz159(((DependantRemoteDTO)this.list_dto1.get(i)).getAaz159());
/*  96 */       lca5.setAaz001(((DependantRemoteDTO)this.list_dto1.get(i)).getAaz001());
/*  97 */       lca5.setEae003(((DependantRemoteDTO)this.list_dto1.get(i)).getEae003());
/*  98 */       lca5.setId(id);
/*  99 */       sess.save(lca5);
/*     */     } 
/* 101 */     sess.flush();
/*     */     
/* 103 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\DependantRemoteBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
