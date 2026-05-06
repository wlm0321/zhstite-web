	var canSave = false;
	
	//清屏
	function clear(){
		odin.reset();
	}
	
	//盘片导入
	function excuteExcel(){
		var gridData=readExcel("2");
		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={};
                listData[i-1].aac003=gridData[i][0];//姓名
                listData[i-1].aae135=gridData[i][1];//身份证
	  		}  			  		
			var queryData = Ext.util.JSON.encode(listData);
			check(queryData,checkSucc,null);
        }    
	}
	
	function checkSucc(response){
		var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
    	
  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	
	 
	 	canSave = true;
	}
	
	//保存
	function save(){
		if(!canSave){
	 		alert("请先导入死亡人员名单！");
	 		return;
	 	}
		
		var benefitListStore=Ext.getCmp("list").store;
    	var saveData = new Array(); 
		
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  			j++;	
	  		}
 		}	
  		
        var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
		odin.submit(document.deathdataForm, saveSucc, null);
	}
	
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	function query(){}
	function compute(){}
	
	function expExcelData1(){
		expExcel("list1");
	} 
	
	function expExcelData2(){
		expExcel("list");
	}
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}

