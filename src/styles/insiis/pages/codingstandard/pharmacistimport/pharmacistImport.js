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
		var gridData=readExcel("23");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].gac001=gridData[i][0];//医保药师代码
				listData[i].gac002=gridData[i][1];//姓名
				listData[i].gac003=gridData[i][2];//医疗机构名称
				listData[i].gac004=gridData[i][3];//性别
				listData[i].gac005=gridData[i][4];//证件类型
				listData[i].gac006=gridData[i][5];//证件号码
				listData[i].gac007=gridData[i][6];//人员状态
				listData[i].gac008=gridData[i][7];//执业地区
				listData[i].gac009=gridData[i][8];//执业类别
				listData[i].gac010=gridData[i][9];//执业范围
				listData[i].gac011=gridData[i][10];//执业单位
				listData[i].gac012=gridData[i][11];//注册证号
				listData[i].gac013=gridData[i][12];//资格证号
				listData[i].gac014=gridData[i][13];//注册日期
				listData[i].gac015=gridData[i][14];//有效期至
				listData[i].gac016=gridData[i][15];//资格证书类别
				listData[i].gac017=gridData[i][16];//信用等级
				listData[i].gac018=gridData[i][17];//违规行为
				listData[i].gac019=gridData[i][18];//执业状态
				listData[i].gac020=gridData[i][19];//合同起始时间
				listData[i].gac021=gridData[i][20];//合同截止时间
				listData[i].gac022=gridData[i][21];//当前审核状态
				listData[i].gac023=gridData[i][22];//入库状态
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
	    
		odin.submit(document.all.PharmacistImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

