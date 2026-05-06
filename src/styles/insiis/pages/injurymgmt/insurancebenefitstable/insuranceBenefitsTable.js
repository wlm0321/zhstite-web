
var ibtObj = {
  "aac001" : null
};

function query(){
	//经办开始日期（始）
	var aae217Start = (document.all.aae217Start.value).replace(/-/g,"");
	//经办开始日期（终）
	var aae217End = (document.all.aae217End.value).replace(/-/g,"");
	// 人员ID 
	var aac001 = ibtObj.aac001;
	if(aae217Start != null && aae217Start != '' && aae217Start != 'undefined'){
		aae217Start = " and e.aae217 >= to_date('" + aae217Start + "','yyyyMMdd') ";
	}else {
		aae217Start = "";
	}
	if(aae217End != null && aae217End != '' && aae217End != 'undefined'){
		aae217End = " and e.aae217 <= to_date('" + aae217End + "','yyyyMMdd') ";
	}else {
		aae217End = "";
	}
	if(aac001 != null && aac001 != '' && aac001 != 'undefined'){
		aac001 = " and a.aac001 = "	+ aac001 + " ";
	}else {
		aac001 = "";
	}	
	var sql = "select e.aaz002,a.aac003,a.aae135,a.eac001,b.alc020,b.alc022,e.aae217, " +	
			          "(select aab004 from ae10 where aaz001 = b.aaz001) aaz001, " +
			          "(select aaa103 from aa10 where aaa100='ALA040' and aaa102 = b.ala040) ala040 " +	
			    "from ac01 a, lc31 b, lc18 c, aa50 d, ae02 e " +
			    "where a.aac001 = b.aac001 and b.aaz127 = c.aaz127 and c.aaz308 = d.aaz308 and d.aaz002 = e.aaz002 " + aae217Start + aae217End + aac001 +
			    "group by e.aaz002,a.aac003,a.aae135,a.eac001,b.aaz001,b.alc020,b.alc022,b.ala040,e.aae217 " + 
			    "order by e.aae217 desc "; 
	//为了添加行序号
	sql = "select rownum nump, x.* from (" + sql + ") x";	
		    		    	    	
	odin.loadPageGridWithQueryParams("list",{querySQL : sql, sqlType : "SQL"});	
}

function advancedQuery(response){
	ibtObj.aac001 = response.aac001;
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
	odin.billPrint("JX20800884",''," aaz002 " + aaz002,false);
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


