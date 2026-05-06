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
		var gridData=readExcel("25");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].gab001=gridData[i][0];//零售药店代码
				listData[i].gab002=gridData[i][1];//零售药店名称
				listData[i].gab003=gridData[i][2];//统一社会信用代码
				listData[i].gab004=gridData[i][3];//法定代表人
				listData[i].gab005=gridData[i][4];//注册资本
				listData[i].gab006=gridData[i][5];//法定代表人证件类型
				listData[i].gab007=gridData[i][6];//法定代表人证件号
				listData[i].gab008=gridData[i][7];//住所
				listData[i].gab009=gridData[i][8];//药品经营许可证号
				listData[i].gab010=gridData[i][9];//经营方式
				listData[i].gab011=gridData[i][10];//发证日期
				listData[i].gab012=gridData[i][11];//有效期至
				listData[i].gab013=gridData[i][12];//经营范围
				listData[i].gab014=gridData[i][13];//企业负责人
				listData[i].gab015=gridData[i][14];//企业负责人联系方式
				listData[i].gab016=gridData[i][15];//经营状态
				listData[i].gab017=gridData[i][16];//地区
				listData[i].gab018=gridData[i][17];//开户银行
				listData[i].gab019=gridData[i][18];//银行开户名称
				listData[i].gab020=gridData[i][19];//银行账号
				listData[i].gab021=gridData[i][20];//医保联系人
				listData[i].gab022=gridData[i][21];//医保联系人电话
				listData[i].gab023=gridData[i][22];//邮箱
				listData[i].gab024=gridData[i][23];//当前审核状态
				listData[i].gab025=gridData[i][24];//入库状态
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
	    
		odin.submit(document.all.PharmacyImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

