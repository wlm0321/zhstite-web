	var selectedRow = null;
	var canSave = false;
	var canDo = false;
	var deleteData = new Array(); 
	var num = 0;
	
	Ext.onReady(function(){
		loadTownInfo(loadTownSucc, null, true, true);		//获取镇街信息
	});
	
	function loadTownSucc(response){
		var townListStore=Ext.getCmp("list1").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record({});
    		rs[i].data.aaa102 = response.data[i].key;	//镇街编码
    		rs[i].data.aaa103 = response.data[i].value;	//名称
    	}
		townListStore.removeAll();
  		townListStore.add(rs);
	}
	
	function loadVillage(a,rowIndex){	//获取镇街下的村组
		var rowData = Ext.getCmp('list1').store.data.itemAt(rowIndex);
		var aaa102 = rowData.get('aaa102');	//镇街编码
		loadVillageInfo(aaa102, loadVillSucc, null, true, true);
		//selectedRow = rowIndex;
		document.all.aaa105.value = aaa102;	//镇街编码
	}
	
	function loadVillSucc(response){
		var villListStore=Ext.getCmp("list2").store;
		if(response.data == null){
			villListStore.removeAll();
			return;
		}
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record({});
    		rs[i].data.aaa100 = response.data[i].aaa100;
    		rs[i].data.aaa102 = response.data[i].aaa102;
    		rs[i].data.aaa103 = response.data[i].aaa103;
    		rs[i].data.aaa104 = response.data[i].aaa104;
    		rs[i].data.aaa105 = response.data[i].aaa105;
    		rs[i].data.aae100 = response.data[i].aae100;
    		rs[i].data.aaz093 = response.data[i].aaz093;
    		rs[i].data.flag = 0;
    	}
		villListStore.removeAll();
  		villListStore.add(rs);
  		canDo = true;
	}

	//function doSelect(){}
		
	function save(){
		odin.submit(document.landtransvillageinputform, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		aaa105 = document.all.aaa105.value;	//镇街编码
		loadVillageInfo(aaa105, loadVillSucc, null, true, true);
		document.all.aaa103.value = "";
	}
	
	function compute(){}
	
	function clear(){
		odin.reset();
	}
	function query(){}



