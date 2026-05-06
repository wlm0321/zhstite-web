var flag1 = false;
var canSave = false; 
var succList = new Array(); 
var erorList = new Array();
function findPersonInfo(response){
	document.all.aac001.value = response.aac001;
	var	aac001 = document.all.aac001.value;
//	aac001 = response.aac001;
	checkPeople(aac001,findpersuc,null);
}

function findpersuc(response)
{
	var data=SysParam.sysdate;
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data = new Array();
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check = true;
		grid1Data[i].data.aac001 = (response.data[i]).aac001;
		grid1Data[i].data.aac003 = (response.data[i]).aac003;
		grid1Data[i].data.aae135 = (response.data[i]).aae135;
		grid1Data[i].data.cwxx = (response.data[i]).cwxx;	
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
	
}

function Add(){
	document.all.flag.value = "0";
	flag = document.all.flag.value ;
	if(aac001!==null&&aac001!==""){
	odin.submit(aac001,flag,saveSucc,null);	
		
	}else{
		odin.getGridJsonData("grid1");
	odin.submit(document.AccountldForm, saveSucc, null);
	}
}
function savaSucc()
{
	
	alert("新增成功");
}
function update(response){
	
	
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
  	}else{  	
	  	odin.getGridJsonData("grid1");
	  	alert(odin.getGridJsonData("grid1"));
		odin.submit(document.AccountldForm,updateSucc,null);
  	}
//	var data=SysParam.sysdate;
//	var grid1Store=Ext.getCmp("grid1").store;
//	var grid1Data = new Array();
//	for(var i=0;i<response.data.length;i++){
//		alert((response.data[i]).check);
//	if((response.data[i]).check == true){
//		odin.getGridJsonData("grid1");
//		alert(odin.getGridJsonData("grid1"));
//	odin.submit(document.AccountldForm, updateSucc, null);
}
function updateSucc(){
	
	alert("更新成功");
}

function excuteExcel(){
	var gridData=readExcel("3");
	var listData=new Array();
	var list=Ext.getCmp("grid1").store;
	if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	            listData[i-1].check=true; 
	            listData[i-1].aac003=gridData[i][0];//姓名
	  			listData[i-1].aae135=gridData[i][1];//身份证
	            }
	}
		  	 var queryData = Ext.util.JSON.encode(listData); 
	  		checkAccount(queryData,checkAccountInfoSucc,null);
	}
	
	
	function  checkAccountInfoSucc(response){	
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
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);		
 		erorList = rs1;
  		flag1 = true; 		
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
		
	}
function expExcelData1(){
	alert(grid2);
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

