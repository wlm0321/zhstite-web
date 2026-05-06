	function doClick(grid,rowIndex,e){
		
		var payListStore=Ext.getCmp("list").store;
		var opseno = payListStore.data.itemAt(rowIndex).get('opseno');
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
}
	
	
	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
	}
	
	function doQuery(){
	
		var querySQL = "Select g.Opseno, a.Eac001, a.Aac003, a.aae135, b.Ead031, b.Ead185, d.Ead151," +
				"(Select Sum(Ead041) From Ad13 Where Ead030 = d.Ead030),d.Ead153,c.aae013 " +
				"From Ac01 a,(Select Aac001, Ead028, Ead185, Ead031  From Ad11  " +
				"Union All  Select Aac001, Ead028, Aae079 Ead185, Ead168 Ead031 From Ad10) b," +
				"Ad13 c, Aa50 e, Ae02 f, Operationaudit g, Ad16 d " +
				"Where a.Aac001 = b.Aac001 And b.Ead028 = c.Ead028 And c.Ead030 = d.Ead030(+) " +
				"And c.Aaz308 = e.Aaz308 And e.Aaz002 = f.Aaz002  And f.Aaz002 = g.Seno " +
				"And a.aac001 = "+document.all.aac001.value;		

    	var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
	}

