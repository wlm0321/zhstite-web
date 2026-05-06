function setgrid(){
	var sql="with aaa as(select eac001, aac003, aae135, -a.ezd003 ezd003, f.aab004,d.aae008 aae008, d.aae009, d.aae010,b.opseno,a.ezd404";
	sql+="  from adf2 a, sbds_userlog b, adf3 c, ad11 e, ae10 f, (select * from kc54  where eaz050 = '1' and aae100 = '1') d ";
	sql+=" where ezd003 <= 0 and a.opseno = b.opseno ";
	sql+=" and a.ezd001 = c.ezd001 and c.ead001 = e.ead001 and e.aaz001 = f.aaz001 and e.aaa121 = 'T20022' and a.aac001 = d.aac001(+) ";
	sql+="  and b.functionid = '300a8511c64e9f40203fe72e9028e62d'";
    if(document.all.begin.value){	
    	sql+=" and to_char(a.aae036, 'yyyymmdd')>="+document.all.begin.value;
    }
    if(document.all.end.value){	
    	sql+=" and to_char(a.aae036, 'yyyymmdd')<="+document.all.end.value;
    }
    sql+=" )";
    sql+=" select  aaa.aac003,aaa.aae135,ccc.aac001,aaa.ezd003,sum(ccc.eac003) eac003,sum(ccc.aic020) aic020,aaa.aab004, ";
    sql+=" sum(ccc.aae022) aae022,sum(ccc.aae020) aae020,bbb.eaz058,bbb.eaz035,aaa.ezd404 from aaa,ab10 bbb,ac43 ccc,sbds_syslog ddd where ";
    sql+=" aaa.opseno=ddd.opseno and ddd.prseno=bbb.prseno and bbb.aae140='10' and bbb.eaz058=ccc.eaz058 ";
    sql+=" and bbb.eaz035=ccc.eaz035 group by aaa.aac003,aaa.aae135,ccc.aac001,aaa.ezd003,aaa.aab004,bbb.eaz058,bbb.eaz035,aaa.ezd404";
    //odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}
function save(){
	var ead001="";
	var gridItemStore=Ext.getCmp("grid1").store;
	var count=0;
	var j=0;
	var saveData=new Array();
	
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get("check")){
			saveData[j]={};
			for(k in gridItemStore.data.itemAt(i).data){
				saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
			}
			count++;
			j++;
		}
	}
	var store = Ext.util.JSON.encode(saveData);//把数组打包成json
	document.all.savedata.value=store;
	document.all.rizhi.value="共"+count+"人次";
	odin.submit(BuJiaoFaCaiWuDaoZhang221YanglaoFrom,saveSucc,null);
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}
function clear(){
}

function getPersonInfo(){
}


