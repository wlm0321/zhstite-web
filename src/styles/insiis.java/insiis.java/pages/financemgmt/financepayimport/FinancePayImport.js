	
	var canSave = false; 

	function excuteExcel(){
		var total = 0.0;
		var listStore=Ext.getCmp("list").store;
		var gridData=readExcel("6");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]=new Ext.data.Record({}); 
	           	listData[i-1].data.recebankacc=gridData[i][0];//账号
                listData[i-1].data.recebanknodename=gridData[i][1];//开户行
	  			listData[i-1].data.money=gridData[i][2];//金额
	  			listData[i-1].data.vouno=gridData[i][3];//凭证编号
	  			listData[i-1].data.receaccname=gridData[i][4];//收款人
	  			listData[i-1].data.transdate=gridData[i][5];//日期
	  			total = total+gridData[i][2];
	  		}  			  		
       		
        }
        
        listStore.removeAll();
  		listStore.add(listData);
  		
  		document.all.num.value = Math.round(gridData.length-1);
  		document.all.total.value = Math.round(total*100)/100;
  		
  		canSave= true;
	}
	 
	
	
	 
	 function save(){
	 	if(!canSave){
	 		odin.alert("请先导入！");
	 		return;
	 	}

	 	

	 	
	 	var listStore=Ext.getCmp("list").store;
		var records="";
		for(var i=0;i<listStore.data.length;i++){
			records=records+listStore.data.itemAt(i).get('vouno')+",";		
		}
		records=records.substr(0,records.length-1); 
		document.all.gridvouno.value=records; 
 		odin.submit(document.financepayimportform,doSuccess,null);
	 } 
	 
	function doSuccess(response){
		odin.alert('保存成功',dother);

	}
	function dother(){
		odin.reset();
	}
	
	function saveFail(response){
		odin.showErrorMessage(response);
	}
	

	
	

