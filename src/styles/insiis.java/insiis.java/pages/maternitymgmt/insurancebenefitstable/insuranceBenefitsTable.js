
var mibtObj = {
  "aac001" : null
};

function query(){	
	//经办开始日期（始）
	var aae217Start = (document.all.aae217Start.value).replace(/-/g,"");
	//经办开始日期（终）
	var aae217End = (document.all.aae217End.value).replace(/-/g,"");
	// 人员ID 
	var aac001 = mibtObj.aac001;
	if(aae217Start != null && aae217Start != '' && aae217Start != 'undefined'){
		aae217Start = " and d.aae217 >= to_date('" + aae217Start + "','yyyyMMdd') ";
	}else {
		aae217Start = "";
	}
	if(aae217End != null && aae217End != '' && aae217End != 'undefined'){
		aae217End = " and d.aae217 <= to_date('" + aae217End + "','yyyyMMdd') ";
	}else {
		aae217End = "";
	}
	if(aac001 != null && aac001 != '' && aac001 != 'undefined'){
		aac001 = " and a.aac001 = "	+ aac001 + " ";
	}else {
		aac001 = "";
	}	
	
	var sql = "select * from(select a.aac003,a.aae135,a.eac001,c.aab004,to_char(b.amc028) amc028,aae217,b.aaz002, to_char(b.amc020) amc020," +	
			  "(select aaa103 from aa10 where aaa100='AMC026' and aaa102 = b.amc026 ) amc026 " +	
			    "from ac01 a , mc02 b , ae10 c, ae02 d " +	
			   "where a.aac001 = b.aac001 and b.aaz001 = c.aaz001 and b.aaz002 = d.aaz002 " + aae217Start + aae217End + aac001 +
			   "union all "+
			   "Select a.Aac003,a.Aae135,a.Eac001,c.Aab004,'' Amc028,Aae217,b.Aaz002,'' Amc020,'' Amc026 "+
			   "From Ac01 a, Mc05 b, Ae10 c, Ae02 d Where a.Aac001 = b.Aac001 And b.Aaz001 = c.Aaz001 "+
			   "And b.Aaz002 = d.Aaz002 " + aae217Start + aae217End + aac001 +
			   ")order by aae217 desc ";  		    			    			    
	//为了添加行序号

	sql = "select rownum nump, x.* from (" + sql + ") x";			    		    	    	
	odin.loadPageGridWithQueryParams("list",{querySQL : sql, sqlType : "SQL"});	
}

function advancedQuery(response){
	mibtObj.aac001 = response.aac001;
	query();
}

function opsenoToRollbackUrl(nump){
	return "<input type='button' value='打印' onclick='print("+nump+")'/>"
}

function print(nump){
	var row = odin.ext.getCmp('list').store.data.itemAt(nump - 1);	
	//document.all.aaz002.value = aa.get("aaz002");
	//document.all.aac001.value=aa.get("aac001");
	//document.all.aac077.value=aa.get("aac077");
	//document.all.eac001.value=aa.get("eac001");
	//document.all.aac003.value=aa.get("aac003");
	//document.all.aae013.value=aa.get("aae013");
	//odin.submit(ZhuanYForm,saveSuccess,failfun); //起什么作用	
	billPrint(row.get("aaz002"));	
}

function billPrint(aaz002){
	odin.billPrint("JX20800885",''," aaz002 " + aaz002,false);
}

function selePrint(){
	var gridItemStore = Ext.getCmp("list").store;
	for(var i = 0; i < gridItemStore.data.length; i++){
		if(gridItemStore.data.itemAt(i).get('selected')){
 			nump = gridItemStore.data.itemAt(i).get('nump');
 			print(nump);
 		}
	}
    odin.reset();
}
function selectedAll(){
	var gridItemStore = Ext.getCmp("list").store;
	var count = 0;
	for(var i = 0; i < gridItemStore.data.length; i++){
		if(gridItemStore.data.itemAt(i).get('selected') == true)
 			count = count + 1;
	}
	if(count == gridItemStore.data.length){
		for(var i = 0; i < gridItemStore.data.length; i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('selected',false);
		}
	}else {
		for(var i = 0; i < gridItemStore.data.length; i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('selected',true);
		}
	}
}


