/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationItemDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.RemotesurvivalaccreditationSaveDTO;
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
/*     */ public class RemotesurvivalaccreditationBS extends BSSupport implements IEvent {
/*     */   private RemotesurvivalaccreditationSaveDTO remotesurvivalaccreditationSaveDTO;
/*     */   private List<RemotesurvivalaccreditationItemDTO> items;
/*     */   
/*     */   public List<RemotesurvivalaccreditationItemDTO> getItems() {
/*  28 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<RemotesurvivalaccreditationItemDTO> items) {
/*  32 */     this.items = items;
/*     */   }
/*     */   
/*     */   public RemotesurvivalaccreditationSaveDTO getRemotesurvivalaccreditationSaveDTO() {
/*  36 */     return this.remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRemotesurvivalaccreditationSaveDTO(RemotesurvivalaccreditationSaveDTO remotesurvivalaccreditationSaveDTO) {
/*  41 */     this.remotesurvivalaccreditationSaveDTO = remotesurvivalaccreditationSaveDTO;
/*     */   }
/*     */   
/*     */   public List<RemotesurvivalaccreditationDTO> findOldageInfo(Long aaz001, String flag) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     CommonQueryBS query = new CommonQueryBS();
/*  47 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/*  50 */     SysCal syscal = new SysCal();
/*     */     
/*  52 */     int temp_date = syscal.getPjym().intValue();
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
/*  78 */     StringBuffer sql = new StringBuffer("select decode(aaz001,37402,'姘?||to_char(rownum),38213,'浼?||to_char(rownum),38214,'浜?||to_char(rownum),47601,'223鏈?||To_Char(Rownum), 47602, '223浜?||To_Char(Rownum), 47603, '223鍥?||To_Char(Rownum), 47604, '223浼?||To_Char(Rownum), 47605, '223鍐?||To_Char(Rownum)  ) row1 , aac001 , eae007,aaz001,aac001 , eac001, aae135,aac003,aae006 ,aac004 ,aae007 from  ( select  a.aac001 aac001 , a.eae007 eae007 ,a.aaz001 aaz001 ,c.eac001 eac001,c.aac003 aac003 ,c.aae135 aae135 ,c.aac004 aac004,a.aae006 , a.aae007  from ac60  a  ,ac62 b  ,ac01 c where  a.aae116 ='0'  and a.aac001=b.aac001 and  a.aac001=c.aac001    and a.aaz001=" + aaz001);
/*  79 */     if (flag != null && flag.equals("0")) {
/*  80 */       sql.append(" and (c.aae135 like '330402%' or c.aae135 like '330411%') ");
/*     */     }
/*  82 */     if (flag != null && flag.equals("1")) {
/*  83 */       sql.append(" and c.aae135 not like '330402%' and c.aae135 not like '330411%' ");
/*     */     }
/*  85 */     sql.append(" order by c.eac001) ");
/*  86 */     query.setQuerySQL(sql.toString());
/*  87 */     System.out.println(sql);
/*  88 */     Vector<?> vector = query.query();
/*  89 */     Iterator<?> iterator = vector.iterator();
/*  90 */     List<RemotesurvivalaccreditationDTO> list1 = new ArrayList<RemotesurvivalaccreditationDTO>();
/*  91 */     while (iterator.hasNext()) {
/*  92 */       HashMap tmp = (HashMap)iterator.next();
/*  93 */       RemotesurvivalaccreditationDTO dto = new RemotesurvivalaccreditationDTO();
/*  94 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  95 */       list1.add(dto);
/*     */     } 
/*  97 */     return list1;
/*     */   }
/*     */ 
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
/* 112 */     HBSession sess = HBUtil.getHBSession();
/* 113 */     Lca4 lca4 = new Lca4();
/* 114 */     CopyIgnoreProperty.copy(this.remotesurvivalaccreditationSaveDTO, lca4);
/* 115 */     sess.save(lca4);
/*     */     
/* 117 */     for (int i = 0; i < this.items.size(); i++) {
/* 118 */       Lca5 lca5 = new Lca5();
/* 119 */       Lca5Id id = new Lca5Id();
/* 120 */       id.setAac001(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAac001());
/* 121 */       id.setAaz308(this.remotesurvivalaccreditationSaveDTO.getAaz308());
/*     */       
/* 123 */       lca5.setAaz159(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAaz159());
/* 124 */       lca5.setAaz001(((RemotesurvivalaccreditationItemDTO)this.items.get(i)).getAaz001());
/* 125 */       lca5.setId(id);
/* 126 */       sess.save(lca5);
/*     */     } 
/* 128 */     sess.flush();
/* 129 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\RemotesurvivalaccreditationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
