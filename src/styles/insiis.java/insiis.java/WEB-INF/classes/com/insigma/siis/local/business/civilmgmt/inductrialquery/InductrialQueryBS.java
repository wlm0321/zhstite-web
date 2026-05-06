/*    */ package WEB.com.insigma.siis.local.business.civilmgmt.inductrialquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.injurymgmt.inductrialquery.InductrialQueryDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InductrialQueryBS
/*    */ {
/*    */   public List<InductrialQueryDTO> takePerson(String filter, String filter_1) throws AppException {
/* 28 */     List<InductrialQueryDTO> list = new ArrayList<InductrialQueryDTO>();
/* 29 */     HBSession session = HBUtil.getHBSession();
/* 30 */     String sql = "select * from (select a.aac003 aac003_1, a.aae135 aae135_1, b.aab001 aab001, i.aab004 aab004, d.alc020 alc020_1, 0 scbz, sum(nvl(f.elc007, 0)) elc007_1, 0 ylbz, 0 gwbz, 0 zsf, sum(nvl(f.elc075 + f.elc076, 0)) jdf, sum(nvl(f.elc019, 0)) elc019, sum(nvl(d.elc054, 0)) elc054 from ac01 a, ab01 b, lc31 d, lc12 f, acd1 g, acd2 h, ae10 i where a.aac001 = f.aac001 and b.aaz001 = i.aaz001 and f.aaz002 = g.aaz002 and d.aaz127 = f.aaz127 and g.aaz308 = h.aaz308 and b.aaz001 = f.aaz001 " + 
/*    */ 
/*    */       
/* 33 */       filter + " group by  a.aac003,a.aae135,b.aab001,i.aab004,d.alc020  union all select a.aac003 aac003_1, a.aae135 aae135_1," + 
/* 34 */       " b.aab001 aab001, i.aab004 aab004, d.alc020 alc020_1, sum(decode(f.ala041,'03',decode(h.aaa036,'300003',h.aae019,0),0)) scbz, 0 elc007_1, 0 ylbz," + 
/* 35 */       " sum(decode(f.ala041,'01',decode(h.aaa036,'300102',h.aae019,0),0)) gwbz,  sum(decode(f.ala041,'01',decode(h.aaa036,'111330',h.aae019,0),0)) zsf, 0 jdf, 0 elc019, sum(nvl(d.elc054, 0)) elc054" + 
/* 36 */       " from ac01 a, ab01 b, lc31 d, lc04 f, acd1 g, acd2 h, ae10 i where a.aac001 = f.aac001 and b.aaz001 = i.aaz001 and f.aaz002 = g.aaz002 and d.aaz127 = f.aaz127 and g.aaz308 = h.aaz308" + 
/* 37 */       " and b.aaz001 = f.aaz001 " + filter + " group by  a.aac003,a.aae135,b.aab001,i.aab004,d.alc020 union all select a.aac003 aac003_1, a.aae135 aae135_1, b.aab001 aab001," + 
/* 38 */       "  i.aab004 aab004, d.alc020 alc020_1, 0 scbz, 0 elc007_1, sum(nvl(f.elc014,0)) ylbz, 0 gwbz, 0 zsf, 0 jdf, 0 elc019, sum(nvl(d.elc054, 0)) elc054 from ac01 a," + 
/* 39 */       "   ab01 b, lc31 d, lcb2 f, acd1 g, acd2 h, ae10 i where a.aac001 = f.aac001 and b.aaz001 = i.aaz001 and f.aaz002 = g.aaz002 and d.aaz127 = f.aaz127 " + 
/* 40 */       "  and g.aaz308 = h.aaz308 and b.aaz001 = f.aaz001 " + filter + " group by  a.aac003,a.aae135,b.aab001,i.aab004,d.alc020 )a where 1=1 " + filter_1;
/*    */     
/* 42 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 43 */     for (Object[] obj : it) {
/* 44 */       if (obj != null) {
/* 45 */         InductrialQueryDTO dto = new InductrialQueryDTO();
/* 46 */         dto.setAac003(new String(obj[0].toString()));
/* 47 */         dto.setAae135(new String(obj[1].toString()));
/* 48 */         dto.setAab001(new Long(obj[2].toString()));
/* 49 */         dto.setAab004(new String(obj[3].toString()));
/* 50 */         dto.setAlc020(new String(obj[4].toString()));
/* 51 */         dto.setScbz(new String(obj[5].toString()));
/* 52 */         dto.setElc007(new String(obj[6].toString()));
/* 53 */         dto.setYlbz(new String(obj[7].toString()));
/* 54 */         dto.setGwbz(new String(obj[8].toString()));
/* 55 */         dto.setZsf(new String(obj[9].toString()));
/* 56 */         dto.setJdf(new String(obj[10].toString()));
/* 57 */         dto.setElc019(new String(obj[11].toString()));
/* 58 */         dto.setElc054(new String(obj[12].toString()));
/* 59 */         list.add(dto);
/*    */       } 
/*    */     } 
/* 62 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public InductrialQueryDTO takeac01(Long aac001) throws AppException {
/* 67 */     HBSession sess = HBUtil.getHBSession();
/* 68 */     InductrialQueryDTO dto = new InductrialQueryDTO();
/* 69 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 70 */     if (ac01 == null) {
/* 71 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*    */     }
/* 73 */     BeanUtil.propertyCopy(ac01, dto);
/* 74 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\inductrialquery\InductrialQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
