function getNET_AC51Info(){
	var begindate=document.all.cae005_1.value.replace(/-/g,"");
	var enddate=document.all.cae005_2.value.replace(/-/g,"");
	getNET_AC51(begindate,enddate,"","","",getNET_AC51Succ,null);
}
function getNET_AC51Succ(response){
	var gridStore=odin.ext.getCmp("grid2").store;
    var grid1Data=new Array(response.data.length);
    for(var i=0;i<response.data.length;i++){
    	grid1Data[i]=new Ext.data.Record({});
    	for( k in response.data[0]){ 
	    	grid1Data[i].data[k]=response.data[i][k];
    	}
     }
     gridStore.removeAll();
  	 gridStore.add(grid1Data);
}
function check(){

}
function saveFail(){
	document.all.flag.value="2";
	save();
}
function onSave(){
	document.all.flag.value="1";
	save();
}
function save(){
	var gridItemStore=Ext.getCmp("grid2").store;
		var saveData=new Array();
		var j=0;
		var i=0;
		var rizhi=document.all.rizhi.value;	
		var flag=document.all.flag.value;	
		for(;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];				
				}			
				j++;
				if(j<5){
					if(gridItemStore.data.itemAt(i).get('aac001')){					
						aac001=gridItemStore.data.itemAt(i).get('aac001');
					}
					rizhi=rizhi+"身份证："+gridItemStore.data.itemAt(i).get('aac002')+
					"姓名："+gridItemStore.data.itemAt(i).get('aac003');
				}
			}}
		    document.all.rizhi.value=rizhi;
		    
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		document.all.grid2Str.value=store;
    	if(!store||saveData==""){
    		alert("请选择要审核的人");
    		return;
    	}
    	odin.submit(NetOneTimeMedicalSubsidiesForm,saveSuccess,null,null);
}
var cae001s;
function saveSuccess(response){
	alert("保存成功");
	if(response.data&&document.all.flag.value=='1' ){
		cae001s=response.data;
		odin.confirm('是否要打印一次性工伤医疗补助金网上申请核准单',showResult,'提示');
		odin.reset();				
	}
	if(document.all.flag.value=='2' ){
	 odin.reset();
	}
}
showResult = function(btn){   
			if(btn=="ok"){
				var cae001=cae001s.split(",");
				for(var i=0;i<cae001.length;i++){
					odin.billPrint("JX20800886",""," cae001 "+cae001[i],true);
				}
			}
			          
		}
function datetoString(date){
  var year = date.getFullYear(); 
  var month =(date.getMonth() + 1).toString(); 
  var day = (date.getDate()).toString();  
  if (month.length == 1) { 
      month = "0" + month; 
  } 
  if (day.length == 1) { 
      day = "0" + day; 
  }
  var dateTime = year + "-" + month + "-" + day;
  return dateTime; 
}

