function getOrgInfo(){
  var aaz001=document.all.aaz001.value;
  if(aaz001!=""){
         findOrgInfo(aaz001,getOrgInfoSuccess,getOrgInfoFail);
	}
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
    if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!=""){
	   getOrgInfo(rs);
    }
}
function getOrgInfoFail(response){
   odin.showErrorMessage(response);
   doOther();
}

function  getOrgInfoSuccess(response){
    document.all.aae044.value=response.data.aae044;
   
    document.all.aae019.value=response.data.aae019;
    var elb001=Date.parseDate(""+response.data.elb001,'Ymd');  
    document.all.elb001.value=elb001.format('Y-m-d');
    var elb002=Date.parseDate(""+response.data.elb002,'Ymd');  
    document.all.elb002.value=elb002.format('Y-m-d');
   
	//odin.setSelectValue("aab033",response.data.aab033);
	odin.setSelectValue("aaz289",response.data.aaz289); 
	var aaz001=document.all.aaz001.value;
	getAb02Info(aaz001,getAb02InfoSuccess,null);
}
function getAb02InfoSuccess(response){
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		var aaz001=document.all.aaz001.value; 
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].eaa018=="1")
  			{			     
  			     ab02Data[i].data.check=true;
  			}
  			else
  			{
  			     ab02Data[i].data.check=false;
  			}
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aab453=response.data[i].aab453;
  			ab02Data[i].data.aaz040=response.data[i].aaz040;
  			ab02Data[i].data.aaz001=aaz001;
  			ab02Data[i].data.aab051=response.data[i].aab051;
  		}       			
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);  		
}   
   function save(){
    var aae020=document.all.aae020.value;
    if(aae020==""||aae020==null){
      alert("请先核定单位缴费！")
      return;
    }
 
	odin.submit(document.BuildInjuryFundForm, saveSuccess, null);
	
   }
   function saveSuccess(response){
    var aaz001=document.all.aaz001.value;
   // odin.alert("保存成功",doOther);
    alert("保存成功");
    var sno=response.data;
    odin.billPrint("yw01010030",""," sno "+sno,true);
    odin.reset();
   
   }
  
  
  	
 function clear(){
   odin.reset();
 }
  ///////////////////////过滤征缴费率////////////////////////
    function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }
	    
    }	
    function doOther(){
      odin.reset();
    }
    function query(){}
    function compute(){}
    
    function calc(){
       var aae019=document.all.aae019.value;
       var aaz289=document.all.aaz289.value;
       if(aae019==""||aae019==null){
          alert("请先检索建设工伤项目信息！");
          return;
       }
       buildInjuryCalc(aaz289,aae019,calcSuccess,dofail);
    }
    
    function calcSuccess(response){
       document.all.aae020.value=response.data;
    }
    function dofail(response){
       odin.showErrorMessage(response);
    }

