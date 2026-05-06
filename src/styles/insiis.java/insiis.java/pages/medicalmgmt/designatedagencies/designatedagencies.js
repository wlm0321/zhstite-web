var flag1 = false;
var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	var clickcount=0;
	
function excuteExcel(){
	var gridData=readExcel("7");
	var listData=new Array();
	var list=Ext.getCmp("list").store;
	if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
//	            listData[i-1].check=true;	
                listData[i-1].abc100=gridData[i][0]; 	//序号			
				listData[i-1].aaz107=gridData[i][1];   //定点医疗机构ID 
				listData[i-1].aae044=gridData[i][2];   //医疗服务机构名称
				listData[i-1].akb029=gridData[i][3];   //审核扣款金额
				listData[i-1].akb030=gridData[i][4];
				listData[i-1].ekf004=gridData[i][5];   
				listData[i-1].akb031=gridData[i][6];   //备注
				
	  		} }
	  		var queryData = Ext.util.JSON.encode(listData);
	  		checkmedcainfo(queryData,checkmedcalinfoSucc,null);
	  		
}

	function checkmedcalinfoSucc(response){
	 	var medcalinfo = Ext.getCmp("list").store;
	 	var medcalinfo1 = Ext.getCmp("list1").store;
    	var rs = new Array();
    	var rs1 = new Array();
    	var j=0;
    	var k=0;
	  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}else{
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				j++;
  			}
    	}
    	
		medcalinfo.removeAll();
  		medcalinfo.add(rs);
  		
  		erorList = rs1;
  		flag1 = true;
  		
 		medcalinfo1.removeAll();
  		medcalinfo1.add(rs1);	
  		
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	 }

function clear(){
	odin.reset();
}
function save(){
	if(clickcount>0){
		 	alert("该数据已保存");
		 	return false;
		 }
		 	var DesignatedagenciesForminfoDTO=Ext.getCmp("list").store;
			var saveData = new Array();
			var j=0;   
	 		for(var i=0;i<DesignatedagenciesForminfoDTO.data.length;i++){  
	 			var check = DesignatedagenciesForminfoDTO.data.itemAt(i).get('check');
	  			if(check==true){
		  			saveData[j]={};
		  			saveData[j].aaz107=DesignatedagenciesForminfoDTO.data.itemAt(i).get('aaz107');
		  			saveData[j].aae044=DesignatedagenciesForminfoDTO.data.itemAt(i).get('aae044');
		  			saveData[j].akb029=DesignatedagenciesForminfoDTO.data.itemAt(i).get('akb029');
		  			saveData[j].akb030=DesignatedagenciesForminfoDTO.data.itemAt(i).get('akb030'); 
		  			saveData[j].ekf004=DesignatedagenciesForminfoDTO.data.itemAt(i).get('ekf004'); 
					saveData[j].akb031=DesignatedagenciesForminfoDTO.data.itemAt(i).get('akb031');            
		  			j++;	
		  		}
	 		}
	 			var gridJsonStr = Ext.util.JSON.encode(saveData);
       		 document.all.saveData.value = gridJsonStr;
	 	odin.submit(document.all.DesignatedagenciesForm,saveSucc,savefail);

		clickcount++;
}
function query(){
	alert("query");
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}
function savefail(rs){
	alert(rs);
}

function expExcelData1(){
		expExcel("list1");
	} 
	
function compute(){
	alert("compute");
}
	function otpExcel(){
		downloadURL.location.href="designatedagencies.xls";
	} 

function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//错误明细
        	if(flag1){
        		var medcalinfo1 = Ext.getCmp("list1").store;
	 			medcalinfo1.removeAll();
  				medcalinfo1.add(erorList);	
    		}	
        }
	}   

