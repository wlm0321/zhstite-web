/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.OldPrintDTO;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OldPrintBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   public void audit() throws AppException {}
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */   
/*    */   public Object save() throws AppException {
/* 32 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<OldPrintDTO> findOldageInfo(String eae003, Long aae002) throws AppException {
/* 38 */     HBSession sess = HBUtil.getHBSession();
/* 39 */     CommonQueryBS query = new CommonQueryBS();
/* 40 */     query.setConnection(sess.connection());
/*    */     
/* 42 */     SysCal syscal = new SysCal();
/* 43 */     int temp_date = DateUtil.addMonths(syscal.getPjym().intValue(), 1);
/* 44 */     System.out.println(temp_date);
/* 45 */     StringBuffer sql = new StringBuffer("select (rownum)  row1,b.aac001, d.aab001,e.aab004,e.aab301, b.eac001,b.aac003,b.aae135,b.aac004,t.aic161,to_char(t.aic162,'yyyy-mm') aic162,b.aae005,(select  sum(f.aae019)  from ac82 g,ac83 f,aa17 j  where g.eaz047=f.eaz047 and f.aaa036=j.aaa036 and g.eae003 = " + 
/* 46 */         eae003 + " and g.aae002=" + aae002 + " and g.aac001=t.aac001 ) hjgz, " + 
/* 47 */         "(select sum(c.aae019)  from ac61 c   where c.aac001=a.aac001  and    c.aaa036 in ('101360','111420','101361','101362','101363','101364','101365') )  lxlf  , (select c.aae019 from ac61 c  where  c.aaa036='101360' and c.aac001=t.aac001     ) glflbt , (select c.aae019 from ac61 c  where  c.aaa036='101361' and c.aac001=t.aac001     ) jtf , (select c.aae019 from ac61 c  where  c.aaa036='101362' and c.aac001=t.aac001     ) dftxf ,  (select c.aae019 from ac61 c  where  c.aaa036='101363' and c.aac001=t.aac001     )  wcf   ,    (select c.aae019 from ac61 c  where  c.aaa036='101364' and c.aac001=t.aac001     ) mqbt   ,    (select c.aae019 from ac61 c  where  c.aaa036='101365' and c.aac001=t.aac001     ) fzbt  ,   (select c.aae019 from ac61 c  where  c.aaa036='111420' and c.aac001=t.aac001     )  zz      from IC10 t,ac60 a,ac01 b ,ab01 d ,ae10 e where t.aic161 IN ('10','11','12','13')  and t.aae140=" + eae003 + "  and a.aac001=t.aac001 and a.aae116='0'   and a.aac001=b.aac001  and d.aaz001=e.aaz001 and d.aaz001=a.aaz001 and t.aae140=a.eae003   group by t.aac001  , b.aac001,b.eac001,b.aac003,b.aae135 ,a.aac001,d.aab001,e.aab004,e.aab301,b.aac004,t.aic161,t.aic162,b.aae005 , rownum  order by row1     ");
/* 48 */     System.out.println(sql.toString());
/* 49 */     query.setQuerySQL(sql.toString());
/* 50 */     Vector<?> vector = query.query();
/* 51 */     Iterator<?> iterator = vector.iterator();
/* 52 */     List<OldPrintDTO> list1 = new ArrayList<OldPrintDTO>();
/* 53 */     while (iterator.hasNext()) {
/* 54 */       HashMap tmp = (HashMap)iterator.next();
/* 55 */       OldPrintDTO dto = new OldPrintDTO();
/* 56 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 57 */       list1.add(dto);
/*    */     } 
/* 59 */     return list1;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OldPrintBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
