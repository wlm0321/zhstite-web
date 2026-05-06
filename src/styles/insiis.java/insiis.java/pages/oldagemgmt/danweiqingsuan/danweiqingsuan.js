function getdanwei(recode){
	
	//document.all.aaz001.value=recode.data.aaz001;
	
	document.all.aab001s.value=recode.data.aab001;
	document.all.aab004s.value=recode.data.aab004;
	//alert(document.all.aaz001.value+"--"+document.all.aab001s.value);
	getInfo(recode.data.aab001,getInfoSucc,null);
	//getAc43();
}
function getInfoSucc(response){
	document.all.zfze.value=response.data.zfze;
	document.all.dwyj.value=response.data.dwyj;
	document.all.gryj.value=response.data.gryj;
	document.all.yjze.value=response.data.yjze;
	document.all.yjzfce.value=response.data.yjzfce;	
}
function getAc43(){
	var aab001=document.all.aab001.value;
	var aaa082=document.all.aaa082.value;
	var sql;
	if(aab001){
		sql=" with aa as(select sum(nvl(aae019,0)) zfze,aab001 from JGQSZF where aab001='"+aab001+"' group by aab001  ),";
		sql+="bb as(select sum(nvl(aae020,0)) dwyj,sum(nvl(aae022,0)) gryj,sum(nvl(sum_totle,0)) yjze,aab001 from JGQSZJ where aab001='"+aab001+"' group by aab001),";
	}else{
		sql=" with aa as(select sum(nvl(aae019,0)) zfze,aab001 from JGQSZF group by aab001  ),";
		sql+="bb as(select sum(nvl(aae020,0)) dwyj,sum(nvl(aae022,0)) gryj,sum(nvl(sum_totle,0)) yjze,aab001 from JGQSZJ group by aab001),";
	}
	if(aaa082){
		sql+=" ee as(select * from ae52 a where aaa082="+aaa082+" and aaz311=(select max(aaz311) from ae52 where aaz001= a.aaz001 and aaa082=a.aaa082))";
	}else{
		sql+=" ee as(select * from ae52 a where aaz311=(select max(aaz311) from ae52 where aaz001= a.aaz001))";
	}	
	sql+=" select cc.aab001,dd.aab004 ,aa.zfze,bb.dwyj,bb.gryj,bb.yjze,(nvl(bb.yjze,0)-nvl(aa.zfze,0))yjzfce,ee.aae008,ee.aae009,ee.aae010,ee.aaa082,cc.aaz001,cc.aab019,cc.aab030,cc.aab020 from ab01 cc, ae10 dd,aa,bb,ee";
	sql+=" where cc.aab001=aa.aab001 and cc.aab001=bb.aab001 and cc.aaz001=dd.aaz001 and cc.aaz001=ee.aaz001(+) and not exists(select 1 from Ab03  where ab03.aaz312='JGDWQS' and aaz001=cc.aaz001) union";
	sql+=" select cc.aab001,dd.aab004,aa.zfze,0 dwyj,0 gryj,0 yjze,(0-nvl(aa.zfze,0)) yjzfce,ee.aae008,ee.aae009,ee.aae010,ee.aaa082,cc.aaz001,cc.aab019,cc.aab030,cc.aab020 from ab01 cc, ae10 dd,aa,ee";
	sql+=" where cc.aab001=aa.aab001 and aa.aab001 not in(select bb.aab001 from bb) and cc.aaz001=dd.aaz001 and cc.aaz001=ee.aaz001(+) and not exists(select 1 from Ab03  where ab03.aaz312='JGDWQS' and aaz001=cc.aaz001) union";
	sql+=" select cc.aab001,dd.aab004,0 zfze,bb.dwyj dwyj,bb.gryj gryj,bb.yjze yjze,nvl(bb.yjze,0) yjzfce,ee.aae008,ee.aae009,ee.aae010,ee.aaa082,cc.aaz001,cc.aab019,cc.aab030,cc.aab020 from ab01 cc, ae10 dd,bb,ee";
	sql+=" where cc.aab001=bb.aab001 and cc.aaz001=dd.aaz001 and bb.aab001 not in(select aa.aab001 from aa) and cc.aaz001=ee.aaz001(+) and not exists(select 1 from Ab03  where ab03.aaz312='JGDWQS' and aaz001=cc.aaz001)";
	
	
	odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}


function save(){
	
    	if(document.all.yjzfce.value>0){
    		if(!document.all.aae008.value){
    		alert("如果支付数据需要填写完整的银行信息");
    		return;
    		} 
    		if(!document.all.aae009.value){
    		alert("如果支付数据需要填写完整的银行信息");
    		return;
    		}
    		if(!document.all.aae010.value){
    		alert("如果支付数据需要填写完整的银行信息");
    		return;
    		}
  /*  		if(!document.all.aae133.value){
    		alert("如果支付数据需要填写完整的银行信息");
    		return;
    		}
    		if(!document.all.aae136.value){
    		alert("如果支付数据需要填写完整的银行信息");
    		return;
    		}*/
    	}
    	odin.submit(DanWeiQingSuanForm,doSuccess,null);
}
function doSuccess(response){
	var aaz001=response.data.zhengjiao;	
	if(aaz001){
		odin.billPrint("JX02011004",""," aaz002 "+aaz001,true);
		odin.billPrint("JX02011004",""," aaz002 "+aaz001,true);
	}
	
	var aab001=response.data.zhifu;
	if(aab001){
		odin.billPrint("JX02011002",""," aaz002 "+aab001,true);
	}
	
	
	alert("保存成功");
	odin.reset();
}
function addrow(){
	var ccc=new Ext.data.Record({});
	ccc.data.check=true;
	ccc.data.aac001=document.all.aac001.value;
	ccc.data.aae140='10';
	ccc.data.aae020=0;
	ccc.data.aae021=0;
	ccc.data.aae022=0;
	ccc.data.aae023=0;
	ccc.data.aae079='2019-01-01';
	Ext.getCmp("grid1").store.add(ccc);
}
function clear(){
}

