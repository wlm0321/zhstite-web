var flag1 = false;
var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	var clickcount=0;
	
function excuteExcel(){
	var gridData=readExcel("28");
	var listData=new Array();
	var list=Ext.getCmp("list").store;
	if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
//	            listData[i-1].check=true;					
			    listData[i-1].ake001   =gridData[i][0];   //医保编码  
				listData[i-1].ake002   =gridData[i][1];   //医保中文名字   
				listData[i-1].aka062   =gridData[i][2];   //英文名字       
				listData[i-1].aka070   =gridData[i][3];   //医保文件类型   
				listData[i-1].aae013   =gridData[i][4];   //备注           
				listData[i-1].aka044   =gridData[i][5];   //招标产品编码   
				listData[i-1].aka043   =gridData[i][6];   //招标诊疗通用名 
				listData[i-1].aka061   =gridData[i][7];   //商品名         
				listData[i-1].aka040   =gridData[i][8];   //剂型           
				listData[i-1].aka074   =gridData[i][9];   //规格           
				listData[i-1].aka052   =gridData[i][10];  //单位           
				listData[i-1].aka041   =gridData[i][11];  //转换比         
				listData[i-1].aka042   =gridData[i][12];  //包装材质       
				listData[i-1].eke001   =gridData[i][13];  //生产企业       
				listData[i-1].eke047   =gridData[i][14];  //限制标记 
				listData[i-1].aka055   =gridData[i][15];  //项目内涵
				listData[i-1].gan001   =gridData[i][16];  //诊疗国家编码     
				listData[i-1].eke004   =gridData[i][17];  //目录批次       
				listData[i-1].aae030   =gridData[i][18];  //生效时间       
				listData[i-1].aae031   =gridData[i][19];  //结束时间       
				listData[i-1].aka063   =gridData[i][20];  //收费类别       
				listData[i-1].aka039   =gridData[i][21];  //目录范围       
				listData[i-1].aka065_1 =gridData[i][22];  //基本医疗       
				listData[i-1].aka065_2 =gridData[i][23];  //离休           
				listData[i-1].aka065_3 =gridData[i][24];  //老办法         
				listData[i-1].aka065_4 =gridData[i][25];  //工伤           
				listData[i-1].aka065_5 =gridData[i][26];  //生育  
				listData[i-1].aka065_6 =gridData[i][27];  //居保    

	  		} }
	  		var queryData = Ext.util.JSON.encode(listData);
	  		checktreatmentinfo(queryData,checkmedcalinfoSucc,null);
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
		 	alert("该诊疗已保存");
		 	return false;
		 }
		 	var treatmentinfo=Ext.getCmp("list").store;
			var saveData = new Array();
			var j=0;   
	 		for(var i=0;i<treatmentinfo.data.length;i++){  
	 			var check = treatmentinfo.data.itemAt(i).get('check');
	  			if(check==true){
		  			saveData[j]={};
		  			saveData[j].ake001=treatmentinfo.data.itemAt(i).get('ake001');     //医保编码         
					saveData[j].ake002=treatmentinfo.data.itemAt(i).get('ake002');     //医保中文名字     
					saveData[j].aka062=treatmentinfo.data.itemAt(i).get('aka062');     //英文名字         
					saveData[j].aka070=treatmentinfo.data.itemAt(i).get('aka070');     //医保文件类型     
					saveData[j].aae013=treatmentinfo.data.itemAt(i).get('aae013');     //备注             
					saveData[j].aka044=treatmentinfo.data.itemAt(i).get('aka044');     //招标产品编码     
					saveData[j].aka043=treatmentinfo.data.itemAt(i).get('aka043');     //招标药品通用名   
					saveData[j].aka061=treatmentinfo.data.itemAt(i).get('aka061');     //商品名           
					saveData[j].aka040=treatmentinfo.data.itemAt(i).get('aka040');     //剂型             
					saveData[j].aka074=treatmentinfo.data.itemAt(i).get('aka074');     //规格             
					saveData[j].aka052=treatmentinfo.data.itemAt(i).get('aka052');     //单位             
					saveData[j].aka041=treatmentinfo.data.itemAt(i).get('aka041');     //转换比           
					saveData[j].aka042=treatmentinfo.data.itemAt(i).get('aka042');     //包装材质         
					saveData[j].eke001=treatmentinfo.data.itemAt(i).get('eke001');     //生产企业         
					saveData[j].eke047=treatmentinfo.data.itemAt(i).get('eke047');      //限制标记  
					saveData[j].aka055=treatmentinfo.data.itemAt(i).get('aka055');      //项目内涵  
					saveData[j].gan001=treatmentinfo.data.itemAt(i).get('gan001');      //诊疗国家编码      
					saveData[j].eke004=treatmentinfo.data.itemAt(i).get('eke004');     //目录批次         
					saveData[j].aae030=treatmentinfo.data.itemAt(i).get('aae030');     //生效时间         
					saveData[j].aae031=treatmentinfo.data.itemAt(i).get('aae031');     //结束时间         
					saveData[j].aka063=treatmentinfo.data.itemAt(i).get('aka063');     //收费类别         
					saveData[j].aka039=treatmentinfo.data.itemAt(i).get('aka039');     //目录范围         
					saveData[j].aka065_1=treatmentinfo.data.itemAt(i).get('aka065_1'); //基本医疗         
					saveData[j].aka065_2=treatmentinfo.data.itemAt(i).get('aka065_2'); //离休             
					saveData[j].aka065_3=treatmentinfo.data.itemAt(i).get('aka065_3'); //老办法           
					saveData[j].aka065_4=treatmentinfo.data.itemAt(i).get('aka065_4'); //工伤             
					saveData[j].aka065_5=treatmentinfo.data.itemAt(i).get('aka065_5'); //生育   
					saveData[j].aka065_6=treatmentinfo.data.itemAt(i).get('aka065_6'); //居保                      

		  			j++;	
		  		}
	 		}
	 	var gridJsonStr = Ext.util.JSON.encode(saveData);
       	document.all.saveData.value = gridJsonStr;
	 	odin.submit(document.all.treatmentImportForm,saveSucc,savefail);
		clickcount++;
}
function query(){
	
}
function saveSucc(){
	alert("保存成功");
}
function savefail(rs){
	alert(rs);
}

function expExcelData1(){
		expExcel("list1");
	} 
	
function compute(){
	
}
function otpExcel(){
	downloadURL.location.href="treatmentimport.xls";
} 

function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//错误明细
        	if(flag1){
        		var treatmentinfo1 = Ext.getCmp("list1").store;
	 			treatmentinfo1.removeAll();
  				treatmentinfo1.add(erorList);	
    		}	
        }
	}   

