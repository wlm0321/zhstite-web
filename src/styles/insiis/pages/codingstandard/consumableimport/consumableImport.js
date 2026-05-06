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
		var gridData=readExcel("71");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i]={}; 
	            listData[i].check=true;
	            listData[i].gan001=gridData[i][0];//序号
				listData[i].gan002=gridData[i][1];//浙江省药械采购平台的产品代码
				listData[i].gan003=gridData[i][2];//浙江省药械采购平台的分类
				listData[i].gan004=gridData[i][3];//浙江省药械采购平台的二级目录
				listData[i].gan005=gridData[i][4];//浙江省药械采购平台的产品名称
				listData[i].gan006=gridData[i][5];//浙江省药械采购平台的投标企业
				listData[i].gan007=gridData[i][6];//统一社会信用代码
				listData[i].gan008=gridData[i][7];//企业名称
				listData[i].gan009=gridData[i][8];//国家医保耗材分类编码
				listData[i].gan010=gridData[i][9];//国家平台流水号
				listData[i].gan011=gridData[i][10];//国家平台UDI-DI
				listData[i].gan012=gridData[i][11];//国家平台的规格型号ID
				listData[i].gan013=gridData[i][12];//国家平台的规格
				listData[i].gan014=gridData[i][13];//国家平台的型号
				listData[i].gan015=gridData[i][14];//国家医保医用耗材分类名称
				listData[i].gan016=gridData[i][15];//注册备案号
				listData[i].gan017=gridData[i][16];//国家平台的单件产品名称
				listData[i].gan018=gridData[i][17];//是否可单独收费
				listData[i].gan019=gridData[i][18];//是否可医保报销
				listData[i].gan020=gridData[i][19];//收费名称
				listData[i].gan021=gridData[i][20];//现浙江省医保材料结算名称
				listData[i].gan022=gridData[i][21];//现收费项目编码
				listData[i].gan023=gridData[i][22];//现浙江省医保材料结算代码
				listData[i].gan024=gridData[i][23];//现浙江省医保材料结算名称
				listData[i].gan025=gridData[i][24];//现收费项目编码
				listData[i].gan026=gridData[i][25];//现浙江省医保材料结算代码
				listData[i].gan027=gridData[i][26];//现浙江省医保材料结算名称
				listData[i].gan028=gridData[i][27];//现收费项目编码
				listData[i].gan029=gridData[i][28];//现浙江省医保材料结算代码
				listData[i].gan030=gridData[i][29];//现浙江省医保材料结算名称
				listData[i].gan031=gridData[i][30];//现收费项目编码
				listData[i].gan032=gridData[i][31];//现浙江省医保材料结算代码
				listData[i].gan033=gridData[i][32];//现浙江省医保材料结算名称
				listData[i].gan034=gridData[i][33];//现收费项目编码
				listData[i].gan035=gridData[i][34];//现浙江省医保材料结算代码
				listData[i].gan036=gridData[i][35];//现浙江省医保材料结算名称
				listData[i].gan037=gridData[i][36];//现收费项目编码
				listData[i].gan038=gridData[i][37];//现浙江省医保材料结算代码
				listData[i].gan039=gridData[i][38];//现浙江省医保材料结算名称
				listData[i].gan040=gridData[i][39];//现收费项目编码
				listData[i].gan041=gridData[i][40];//现浙江省医保材料结算代码
				listData[i].gan042=gridData[i][41];//现浙江省医保材料结算名称
				listData[i].gan043=gridData[i][42];//现收费项目编码
				listData[i].gan044=gridData[i][43];//现浙江省医保材料结算代码
				listData[i].gan045=gridData[i][44];//现浙江省医保材料结算名称
				listData[i].gan046=gridData[i][45];//现收费项目编码
				listData[i].gan047=gridData[i][46];//现浙江省医保材料结算代码
				listData[i].gan048=gridData[i][47];//现浙江省医保材料结算名称
				listData[i].gan049=gridData[i][48];//现收费项目编码
				listData[i].gan050=gridData[i][49];//现浙江省医保材料结算代码
				listData[i].gan051=gridData[i][50];//现浙江省医保材料结算名称
				listData[i].gan052=gridData[i][51];//现收费项目编码
				listData[i].gan053=gridData[i][52];//现浙江省医保材料结算代码
				listData[i].gan054=gridData[i][53];//现浙江省医保材料结算名称
				listData[i].gan055=gridData[i][54];//现收费项目编码
				listData[i].gan056=gridData[i][55];//现浙江省医保材料结算代码
				listData[i].gan057=gridData[i][56];//现浙江省医保材料结算名称
				listData[i].gan058=gridData[i][57];//现收费项目编码
				listData[i].gan059=gridData[i][58];//现浙江省医保材料结算代码
				listData[i].gan060=gridData[i][59];//现浙江省医保材料结算名称
				listData[i].gan061=gridData[i][60];//现收费项目编码
				listData[i].gan062=gridData[i][61];//现浙江省医保材料结算代码
				listData[i].gan063=gridData[i][62];//现浙江省医保材料结算名称
				listData[i].gan064=gridData[i][63];//现收费项目编码
				listData[i].gan065=gridData[i][64];//现浙江省医保材料结算代码
				listData[i].gan066=gridData[i][65];//现浙江省医保材料结算名称
				listData[i].gan067=gridData[i][66];//现收费项目编码
				listData[i].gan068=gridData[i][67];//现浙江省医保材料结算代码
				listData[i].gan069=gridData[i][68];//现浙江省医保材料结算名称
				listData[i].gan070=gridData[i][69];//现收费项目编码
				listData[i].gan071=gridData[i][70];//现浙江省医保材料结算代码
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
	    
		odin.submit(document.all.ConsumableImportForm,saveSuccess,null);
		
		clickcount++;
	}
	
	function saveSuccess(response){
	 	alert("保存成功！");
	 	odin.reset();
	}
	
	

