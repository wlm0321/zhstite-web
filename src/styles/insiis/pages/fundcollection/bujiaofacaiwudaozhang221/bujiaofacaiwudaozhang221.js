function setgrid(){
	var sql="select eac001, aac003, aae135, -a.ezd003 ezd003, f.aab004,d.aae008 aae008, d.aae009, d.aae010,";
	sql+="( select bb.EAD168 from sbds_syslog aa,adf3 bb where aa.prseno=bb.prseno and bb.aaa121='A20062' and aa.opseno=b.opseno) ybje,";
	sql+="( select bb.ead001 from sbds_syslog aa,adf3 bb where aa.prseno=bb.prseno and bb.aaa121='A20062' and aa.opseno=b.opseno) ead001";
	sql+="  from adf2 a, sbds_userlog b, adf3 c, ad11 e, ae10 f, (select * from kc54  where eaz050 = '1' and aae100 = '1') d ";
	sql+=" where ezd003 <= 0 and a.opseno = b.opseno ";
	sql+=" and a.ezd001 = c.ezd001 and c.ead001 = e.ead001 and e.aaz001 = f.aaz001 and e.aaa121 = 'T20022' and a.aac001 = d.aac001(+) ";
	sql+=" and exists( select 1 from sbds_syslog aa,adf3 bb where aa.prseno=bb.prseno and bb.aaa121='A20062' and aa.opseno=b.opseno)";
	sql+="  and b.functionid = '300a8511c64e9f40203fe72e9028e62d' ";
	sql+=" and exists( select 1 from sbds_syslog aa,adf3 bb,ad10 cc where  cc.ead001=bb.ead001 and cc.ead136='0' and aae017='0'";
    sql+=" and  aa.prseno=bb.prseno and bb.aaa121='A20062' and aa.opseno=b.opseno) ";
    if(document.all.begin.value){	
    	sql+=" and to_char(a.aae036, 'yyyymmdd')>="+document.all.begin.value;
    }
    if(document.all.end.value){	
    	sql+=" and to_char(a.aae036, 'yyyymmdd')<="+document.all.end.value;
    }
    sql+=" order by aab004";
    //odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}
function save(){
	var ead001="";
	var gridItemStore=Ext.getCmp("grid1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get("check")){
			if(ead001==""){
				ead001=gridItemStore.data.itemAt(i).get("ead001");
			}else{
				ead001=ead001+","+gridItemStore.data.itemAt(i).get("ead001");
			}
			count++;
		}
	}

	document.all.savedata.value=ead001;
	document.all.rizhi.value="共"+count+"人次";
	odin.submit(BuJiaoFaCaiWuDaoZhang221From,saveSucc,null);
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}
function clear(){
}

function getPersonInfo(){
}


