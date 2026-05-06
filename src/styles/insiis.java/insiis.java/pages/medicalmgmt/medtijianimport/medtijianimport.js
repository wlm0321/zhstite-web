var flag1 = false;
var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	var clickcount=0;
	
function excuteExcel(){
	var gridData=readExcel("5");
	var listData=new Array();
	var list=Ext.getCmp("list").store;
	if(gridData!=null){
  		for(var i=1;i<gridData.length;i++){
  			listData[i]={}; 
            listData[i].abc100=gridData[i][0]; 	//序号			
			listData[i].aac003=gridData[i][1];   //姓名
			listData[i].aae135=gridData[i][2];   //身份证
			listData[i].eke083=gridData[i][3];   //发放金额
			listData[i].aae013=gridData[i][4];   //备注
			
  		} 
	  }
	var eke054=document.all.eke054.value;  		
	var queryData = Ext.util.JSON.encode(listData);
	checkmedinfo(eke054,queryData,checkmedcalinfoSucc,null);
	  		
}

	function checkmedcalinfoSucc(response){
	 	var medcalinfo = Ext.getCmp("list").store;
	 	var medcalinfo1 = Ext.getCmp("list1").store;
    	var rs = new Array();
    	var rs1 = new Array();
    	var j=0;
    	var k=0;
  		for(var i=0;i<response.data.length;i++){
			if(response.data[i].flag=='0'){
				rs1[k] = new Ext.data.Record(response.data[i]);
				k++;
			}else{
				rs[j] = new Ext.data.Record(response.data[i]);
				rs[j].data.check = true;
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
 	var saveDataDTO=Ext.getCmp("list").store;
	var saveData = new Array();
	var j=0;   
	for(var i=0;i<saveDataDTO.data.length;i++){  
		var check = saveDataDTO.data.itemAt(i).get('check');
		if(check==true){
  			saveData[j]={};
  			saveData[j].aac003=saveDataDTO.data.itemAt(i).get('aac003');  //姓名
  			saveData[j].aae135=saveDataDTO.data.itemAt(i).get('aae135');  //身份证
  			saveData[j].eke083=saveDataDTO.data.itemAt(i).get('eke083');  //发放金额
			saveData[j].aae013=saveDataDTO.data.itemAt(i).get('aae013');  //备注     
  			j++;	
  		}
	}
 	var gridJsonStr = Ext.util.JSON.encode(saveData);
   	document.all.saveData.value = gridJsonStr;
 	odin.submit(document.all.MedtijianImportForm,saveSucc,savefail);

	clickcount++;
}

function query(){
	alert("query");
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}

function savefail(response){
	odin.showErrorMessage(response);
//   	odin.reset();
}

function expExcelData1(){
	expExcel("list1");
} 
	
function compute(){
	alert("compute");
}
	function otpExcel(){
//		alert("otpExcel");
		downloadURL.location.href="medtijianimport.xls";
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

