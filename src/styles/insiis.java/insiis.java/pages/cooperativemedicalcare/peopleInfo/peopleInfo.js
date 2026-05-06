function checkPersonInfo(recode){
	var aac001=recode.aac001;
	document.all.aac001.value=aac001;
	getlist1();
	getlist2();
}
function getlist1(){
	var sql="select ac20.aac001,ab01.aaz001,ae10.aab004,ab01.aab001,ac20.aaz289,ac20.aic020,ac20.aac031,ac02.aac033,ac02.aac008,ac02.aae036,ac20.aae140 ";
	sql=sql+" from ac02 ac02,ac20 ac20,ab01 ab01,ae10 ae10 where ac02.aaz159=ac20.aaz159 and ac20.aac001=ac02.aac001";
	sql=sql+" and ac20.aae140=ac02.aae140 and ac20.aae140 in('25','27') and ab01.aaz001=ac20.aaz001 and ae10.aaz001=ac20.aaz001";
	sql=sql+" and ac20.aaz289 not in('2704','2701')";
	if(!document.all.aac001.value){
		alert("请输入人员");
		return ;
	}else{
	 sql=sql+" and ac20.aac001="+document.all.aac001.value;
	}
	//odin.alert(sql);
	odin.loadPageGridWithQueryParams("list1",{querySQL:sql,sqlType:"SQL"});
}
function getlist2(){
	var sql="select ac43.aac001,ab01.aab001,ae10.aab004,ac43.aaz289,floor(ac43.aae003/100) aae001,ac43.aae002,ac43.aic020,ac43.aae140, ";
	sql=sql+" ac43.aae020,ac43.aae021,ac43.aae022,ac43.aae023,ac43.aae024,ac43.aae025,ac43.eac002,ac43.aae017,ac43.aae078,ac43.aae079 ";
	sql=sql+" from ac43 ac43,ab01 ab01,ae10 ae10 where ac43.aae140 in('25','27') and aaz289 not in('2704','2701')"
	sql=sql+" and ac43.aaz001=ab01.aaz001 and ac43.aaz001=ae10.aaz001";
	if(!document.all.aac001.value){
		alert("请输入人员");
		return ;
	}else{
	 sql=sql+" and ac43.aac001="+document.all.aac001.value;
	}
	sql=sql+" order by floor(ac43.aae003/100),aae140"
	//odin.alert(sql);
	odin.loadPageGridWithQueryParams("list2",{querySQL:sql,sqlType:"SQL"});
}

