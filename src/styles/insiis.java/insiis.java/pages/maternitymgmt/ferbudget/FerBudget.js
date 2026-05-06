var canSave=0;
function query()
{
	var ksny=document.all.ksny.value;
	var jsny=document.all.jsny.value;
	if(ksny==''||ksny==null)
	{
		alert("请输入开始年月！");
		return;
	}
	if(jsny==''||jsny==null)
	{
		alert("请输入结束年月！");
		return;
	}
	var sql="select rownum,aab019,rs,syjt from(select s1 aab019, s2 rs, s3 syjt from (select (select aaa103 from aa10 where aaa100 = 'AAB301' and aaa102 = aab301) || aaa103 s1," +
			"count(eac001) s2, sum(nvl(syjt, 0)) s3 from (select aab301 aab301, decode(AAA103, '22', '事业', '20', '事业', '30', '机关', '23',  '事业', '21', '事业', '24', '事业', '') aaa103," +
			"count(eac001) eac001, SUM(syjt) syjt from (select b.eac001 eac001, d.aab301 aab301, b.aac003 aac003, c.aab019 AAA103,  d.aab004 aab004, " +
			"(select nvl(h.aae019, 0)  from ac73 h where h.aaz308 = a.aaz308 and h.aaa036 = '400001' and h.aae019 > 0) syjt from mc02 a, " +
			"ac01 b, ab01 c, ae10 d, ac73 e, ae02 g, ab03 h where a.aac001 = b.aac001 and a.aaz001 = c.aaz001 and a.aaz001 = d.aaz001 " +
			"and h.aaz001 = c.aaz001 and h.aaz312 = 'tcq001' and h.aaz313 = '1' and a.aaz308 = e.aaz308 and e.aaa036 in ('400002', '400004') " +
			"and g.aaz002 = a.aaz002 and to_char(g.aae217, 'yyyymmdd') > (to_char(sbp_common.F_AddMonths("+ksny+", -1)) || '25') and " +
			"to_char(g.aae217, 'yyyymmdd') < (to_char("+jsny+") || '25') and c.aab019 in  ('21', '30', '23', '22', '20', '24') ) " +
			"where syjt > 0 GROUP BY aab301, aaa103, eac001) group by aaa103, aab301) order by s1) order by rownum";
	 var params = {};
	//odin.alert(sql);
     params.querySQL = sql;
     params.sqlType = "SQL";
     odin.loadPageGridWithQueryParams('grid1', params);
	 canSave=1;		
}
function clear()
{
	odin.reset();
}
function save()
{
	if(canSave==1)
	{
		odin.submit(FerBudgetForm,saveSucc,null);
	}
	else
	{
		alert("请先进行查询！");
		return;
	}
}
function saveSucc()
{
	alert("保存成功！");
	odin.reset();
}

