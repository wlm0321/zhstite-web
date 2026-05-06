				
				
    			
function getPerInfo(response){
	var aac001 = response.aac001;
	document.all.aac001.value = aac001;
	var querySQL="select aaz223, eaz058, eaz035, aaa027, aab001,aab004, aae002, aae003, aaa115,"+
 "aab033, aac001, a.aaz001, aae140, eac002, eac003, aic020, aae020,"+
 "aae021, aae022, aae023, aae058, aaz289,"+
 "ezd001,  aae078, aae079 from ac43  a,ab01 b,ae10 c" +
			" where aac001 = "+aac001+" and aae140 = '10' " +
			" and eac002 = '0' and a.eac003=1 and ezd001 = '10' and aae017 = '0'" +
			" and a.aaz001=b.aaz001 and a.aaz001=c.aaz001";
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
   // odin.alert(querySQL);
    odin.loadPageGridWithQueryParams('grid3', params);	
}    

function save(){
	//lowdeferedapplyform
	odin.submit(document.lowdeferedapplyform,saveSucc,null);
}

function saveSucc(response){
	odin.alert("保存成功！")
	odin.reset();
}

function query(){}

function compute(){}

function clear(){
	odin.reset();
}

