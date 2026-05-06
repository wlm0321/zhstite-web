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
		var gridData=readExcel("29");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].gaa001=gridData[i][0];//医疗机构代码
				listData[i].gaa002=gridData[i][1];//医疗机构名称
				listData[i].gaa003=gridData[i][2];//统一社会信用代码
				listData[i].gaa004=gridData[i][3];//法定代表人
				listData[i].gaa005=gridData[i][4];//法人单位名称
				listData[i].gaa006=gridData[i][5];//主要负责人
				listData[i].gaa007=gridData[i][6];//地址
				listData[i].gaa008=gridData[i][7];//床位数
				listData[i].gaa009=gridData[i][8];//执业许可有效期限
				listData[i].gaa010=gridData[i][9];//经营性质
				listData[i].gaa011=gridData[i][10];//登记号
				listData[i].gaa012=gridData[i][11];//诊疗科目
				listData[i].gaa013=gridData[i][12];//地区
				listData[i].gaa014=gridData[i][13];//医疗机构类别
				listData[i].gaa015=gridData[i][14];//医保办邮箱
				listData[i].gaa016=gridData[i][15];//医院等级
				listData[i].gaa017=gridData[i][16];//医院等次
				listData[i].gaa018=gridData[i][17];//隶属关系
				listData[i].gaa019=gridData[i][18];//经济类型
				listData[i].gaa020=gridData[i][19];//银行开户名称
				listData[i].gaa021=gridData[i][20];//银行账号
				listData[i].gaa022=gridData[i][21];//开户银行
				listData[i].gaa023=gridData[i][22];//医保办电话
				listData[i].gaa024=gridData[i][23];//分管医保院领导
				listData[i].gaa025=gridData[i][24];//分管医保院领导电话
				listData[i].gaa026=gridData[i][25];//医保办负责人
				listData[i].gaa027=gridData[i][26];//医保办负责人电话
				listData[i].gaa028=gridData[i][27];//当前审核状态
				listData[i].gaa029=gridData[i][28];//入库状态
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
	    
		odin.submit(document.all.HospitalImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

