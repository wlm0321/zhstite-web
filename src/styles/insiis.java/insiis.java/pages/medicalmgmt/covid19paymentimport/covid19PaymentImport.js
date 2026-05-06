

	var flag = false;
	var erorList = new Array();
	var clickcount=0;

	function clear(){ 
		odin.reset();
	}
	
	function otpExcel(){
		downloadURL.location.href="covid19PaymentImport.xls";
	}
	
	function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//错误明细
        	if(flag){
        		var medcalinfo = Ext.getCmp("list1").store;
	 			medcalinfo.removeAll();
  				medcalinfo.add(erorList);	
    		}	
        }
	}

	//////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("41");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=2;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].num=gridData[i][0];//序号
	           	listData[i].aae002=gridData[i][1];
	           	listData[i].aab303=gridData[i][2];
	  			listData[i].aab302=gridData[i][3];
	  			listData[i].aab300=gridData[i][4];
	  			listData[i].aab301=gridData[i][5];
	           	listData[i].aaz107=gridData[i][6];
	  			listData[i].aaz108=gridData[i][7];
	  			listData[i].aae044=gridData[i][8];
	  			listData[i].aka101=gridData[i][9];
	           	listData[i].aka130=gridData[i][10];
	  			listData[i].aaz216=gridData[i][11];
	  			listData[i].ake010=gridData[i][12];
	  			listData[i].aac003=gridData[i][13];
	           	listData[i].aaa029=gridData[i][14];
	  			listData[i].aae135=gridData[i][15];
	  			listData[i].aac002=gridData[i][16];
	  			listData[i].aac004=gridData[i][17];
	           	listData[i].aae005=gridData[i][18];
	  			listData[i].aab304=gridData[i][19];
	  			listData[i].akc191=gridData[i][20];
	  			listData[i].ekc005=gridData[i][21];
	           	listData[i].akc196=gridData[i][22];
	  			listData[i].ekc006=gridData[i][23];
	  			listData[i].akc197=gridData[i][24];
	  			listData[i].ekc007=gridData[i][25];
	           	listData[i].akc198=gridData[i][26];
	  			listData[i].ekz013=gridData[i][27];
	  			listData[i].aae140=gridData[i][28];
	  			listData[i].eke130=gridData[i][29];
	           	listData[i].eke131=gridData[i][30];
	  			listData[i].akc264=gridData[i][31];
	  			listData[i].akc253=gridData[i][32];
	  			listData[i].eke060=gridData[i][33];
	  			listData[i].akb081=gridData[i][34];
	  			listData[i].elc007=gridData[i][35];
	           	listData[i].ake039=gridData[i][36];
	  			listData[i].ake029=gridData[i][37];
	  			listData[i].eke045=gridData[i][38];
	  			listData[i].akb067=gridData[i][39];
	           	listData[i].akb068=gridData[i][40];
	  			listData[i].aae013=gridData[i][41];
	  		}
	  		var checkData = Ext.util.JSON.encode(listData);
        	check(checkData,checkInfoSuccess,null);  
        } else {
        	Ext.getCmp("panel0").collapse(true);
        }
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkInfoSuccess(response){
	 	
	 	var listStore = Ext.getCmp("list").store;
	 	var list1Store = Ext.getCmp("list1").store;
    	var rs = new Array();
    	var rs1 = new Array();
    	var j=0;
    	var k=0;
	  	for(i=0;i<response.data.length;i++){
  			if(response.data[i].check){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				j++;
  			}else{
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
    	
		listStore.removeAll();
  		listStore.add(rs);
  		
  		erorList = rs1;
  		flag = true;
  		
 		list1Store.removeAll();
  		list1Store.add(rs1);	
  		
		Ext.getCmp("panel0").collapse(true);

	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	
	 }
	 
	 function expExcelData(){
		expExcel("list1");
	}
	
	function save(){
		if(clickcount>0){
		 	alert("该数据已保存");
		 	return false;
		}
		var gridItemStore=Ext.getCmp("list").store;
		if(gridItemStore.data.length==0){
			alert("没有录入的数据，请不要点击保存");
			return false;
	  	}
		var saveData=new Array();
		var j=0;
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}
		}
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
	    document.all.grid1Data.value=store;
	    
		odin.submit(document.all.Covid19PaymentImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

