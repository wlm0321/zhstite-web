var flag = false;
var erorList = new Array();
var clickcount=0;

	function clear(){ 
		odin.reset();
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
		var gridData=readExcel("18");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].gaf001=gridData[i][0];//单位名称
				listData[i].gaf002=gridData[i][1];//人员编码
				listData[i].gaf003=gridData[i][2];//姓名
				listData[i].gaf004=gridData[i][3];//证件类型
				listData[i].gaf005=gridData[i][4];//证件号码
				listData[i].gaf006=gridData[i][5];//性别
				listData[i].gaf007=gridData[i][6];//民族
				listData[i].gaf008=gridData[i][7];//政治面貌
				listData[i].gaf009=gridData[i][8];//学历
				listData[i].gaf010=gridData[i][9];//专业
				listData[i].gaf011=gridData[i][10];//部门
				listData[i].gaf012=gridData[i][11];//职务
				listData[i].gaf013=gridData[i][12];//职务职级
				listData[i].gaf014=gridData[i][13];//职称
				listData[i].gaf015=gridData[i][14];//人员状态
				listData[i].gaf016=gridData[i][15];//审核状态
				listData[i].gaf017=gridData[i][16];//入库状态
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
			alert("没有录入的人，请不要点击保存");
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
	    
		odin.submit(document.all.WorkerImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

