var flag1 = false;
var canSave = false; 
	var succList = new Array(); 
	var erorList = new Array();
	
	
function excuteExcel(){
	var aae013 = "";
	var gridData=readExcel("13");
	var listData=new Array();
	var list=Ext.getCmp("list").store;
	if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	            listData[i-1].check=true;					
	           	listData[i-1].aaz289s=gridData[i][0];//缴费档次
                listData[i-1].aac003=gridData[i][1];//姓名
                
	  			listData[i-1].aae135=gridData[i][2];//身份证
	  			listData[i-1].aac013=gridData[i][3];//户口性质
	  			listData[i-1].aab001=gridData[i][5];//danwei
	  			listData[i-1].eab009=gridData[i][4];
	  			listData[i-1].eab030=gridData[i][5];
	  			listData[i-1].aae058=gridData[i][12];
	  			listData[i-1].aae003=gridData[i][9];
	  			listData[i-1].aae079=gridData[i][8];
	  			if(gridData[i][10]=="√"){
	  			listData[i-1].jfxz="按年缴费"}
	  			if(gridData[i][11]=="√"){
	  			listData[i-1].jfxz="一次性缴费"};
	  		} }
	  		document.all.aae013.value = aae013;
	  		var queryData = Ext.util.JSON.encode(listData);
	  		checkAccountInfoIsRight(queryData,checkAccountInfoSucc,null);
	  		
	  		
}

	function checkAccountInfoSucc(response){
	 	
	 	var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
    	var aae013="";
  		for(i=0;i<response.data.length;i++){
  			if(response.data[i].flag=='1'){
//  				alert(response.data[i].jfbt);
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择
  				j++;
  				if(j<4){
	  				aae013 = aae013 + response.data[i].aac003;
	  			}
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
    	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		
  		erorList = rs1;
  		flag1 = true;
  		
//  		benefitListStore1.removeAll();
//  		benefitListStore1.add(rs1);	
	 	aae013 = aae013 + ",共："+ j + "条";
	 	document.all.aae013.value=aae013;
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	 }

function clear(){
	
}
function save(){
	odin.getGridJsonData("list");
	odin.submit(document.importform, saveSucc, null);
	
}
function query(){
	
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}

function expExcelData1(){
	alert(list);
		expExcel("list1");
	} 
	
function compute(){
	
}
	function otpExcel(){
		downloadURL.location.href="czgs.xls";
	} 

function beforeTabChange(tabPanel,newTab,currentTab){
        if(newTab.getId()=="tab2"){//历史发放明细
        	if(flag1){
        		var benefitListStore1 = Ext.getCmp("list1").store;
	 			benefitListStore1.removeAll();
  				benefitListStore1.add(erorList);	
    		}	
        }
	}   

