function clear(){
	odin.reset();
}

var flag1=false;
var flag2=false;
var isCheck=false;
function changeFlag2(){
//	if(flag2 == false){
//		flag2 = true;
//	}
//	if(flag2 == true){
//		flag2 =false;
//	}
flag2 =!flag2;
document.all.flag2.value = -(document.all.flag2.value);
}

function excuteExcel(){
	var gridData=readExcel("6");
	var listData=new Array();
	var list=Ext.getCmp("grid1").store;
	if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	            listData[i-1].check=true; 
	            listData[i-1].aac003=gridData[i][0];//姓名
	  			listData[i-1].aae135=gridData[i][1];//身份证
	  			listData[i-1].eic029=gridData[i][2];
	  			listData[i-1].eic032=gridData[i][3];
	  			listData[i-1].aac014=gridData[i][4];
	  			listData[i-1].eic026=gridData[i][5];
	            }
	}
		  	 var queryData = Ext.util.JSON.encode(listData); 
//	  		checkAccount(queryData,checkAccountInfoSucc,null);
		verificationInformation(queryData,verificationInformationSuccess,null);
}

function  verificationInformationSuccess(response){	
	 	var benefitListStore = Ext.getCmp("grid1").store;
	 	var benefitListStore1 = Ext.getCmp("grid2").store;	
    	var rs = new Array();
    	var rs1 = new Array();
    	var j=0;
    	var k=0;	
  			for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				rs[j].data.aac003 = response.data[i].aac003;
  				rs[j].data.aae135 = response.data[i].aae135;
  				rs[j].data.eic029 = response.data[i].eic029;
  				rs[j].data.eic032 = response.data[i].eic032;
  				rs[j].data.aac014 = response.data[i].aac014;
  				rs[j].data.eic026 = response.data[i].eic026;
  				rs[j].data.aac001 = response.data[i].aac001;
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				rs1[k].data.aac003 = response.data[i].aac003;
  				rs1[k].data.aae135 = response.data[i].aae135;
  				rs1[k].data.eic029 = response.data[i].eic029;
  				rs1[k].data.eic032 = response.data[i].eic032;
  				rs1[k].data.aac014 = response.data[i].aac014;
  				rs1[k].data.eic026 = response.data[i].eic026;
  				rs1[k].data.cw = response.data[i].cwxx;
//  				alert(rs1[k].data.cw);
  				k++;
  			}
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);
  			
// 		erorList = rs1;
  		flag1 = true; 		
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
		
	}
	
function findPersonInfo(record){
	document.all.aac001.value = record.aac001;
	document.all.aac003.value = record.aac003;
	document.all.aae135.value = record.aae135;
//	alert(document.all.aac003.value);
//	alert(document.all.aae135.value);
}

function save(){
	if(flag2 == true){
		if(flag1 == true){
			odin.ext.getCmp('grid1').stopEditing();
			var store = odin.ext.getCmp('grid1').store;
  			var isCheck = false;
  			document.all.flag.value="1";
  			for(i=0;i<store.getCount();i++){
  			    var rs = store.getAt(i);   
  			    if(rs.get('check')==true){
  		       isCheck = true;}
  			}
  			if(isCheck==false){
  		 	  alert("请选择数据");
  		 	  return false;
 	 		}
 	 		odin.getGridJsonData("grid1");
 	 		odin.submit(document.EnterprisesTeacherImportFrom,updateSucc,null);	
		}else{
			alert("请导入数据")
			return false;
		}
		
	}
  	if(flag2 == false){
  		var aac001 = document.all.aac001.value;
  		var eic029 = document.all.eic029.value;
  		var eic032 = document.all.eic032.value;
  		var aac014 = document.all.aac014.value;
  		var eic026 = document.all.eic026.value;
  		
  		if(aac001 == null || aac001 == ""){
  			alert("请输入人员后在保存");
  			return false;
  		}
  		if(eic029 == null || eic029 == ""){
  			alert("请输入原补贴标准后在保存");
  			return false;
  		}
  		if(eic032 == null || eic032 == ""){
  			alert("请输入现实行发放补贴标准后在保存");
  			return false;
  		}
  		if(aac014 == null || aac014 == ""){
  			alert("请输入职称后在保存");
  			return false;
  		}
  		if(eic026 == null || eic026 == ""){
  			alert("请输入职务后在保存");
  			return false;
  		}
		
		odin.submit(document.EnterprisesTeacherImportFrom,updateSucc,null);
  	}
  	

}
function updateSucc(response){
	alert("保存成功");
	clear();
}

function expExcelData1(){
//	alert(grid2);
		expExcel("grid2");
}
function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){
        	if(flag1){
        		var benefitListStore1 = Ext.getCmp("grid2").store;
	 			benefitListStore1.removeAll();
  				benefitListStore1.add(erorList);	
    		}	
        }
	}   

