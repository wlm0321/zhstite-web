function clear(){
	odin.reset();
}
function query1(){
	var aac001 =  document.all.aac001.value ; 
    //信息
	query(aac001,getqueryuccess,null); 
}
function save(){
	var aac001 =  document.all.aac001.value ; 
	if(aac001==null||aac001==""){
		alert("请输入人员信息");
  		return;
	}
	doSave(aac001,doSaveSuccess,doSaveSuccess,null,null);
	 
}
function doSaveSuccess(response){
		alert("上传成功");
		query1();
	} 

function checkRetrieAdminAudit(response){ 
	var aac001 = response.aac001; 
	document.all.aac001.value = aac001; 
    //信息
	query(aac001,getqueryuccess,null); 
}

function getqueryuccess(response){
	    var gridStore=Ext.getCmp("ac01").store;
       	var rs=new Array(response.data.length);
       	for(i=0;i<response.data.length;i++){
			rs[i] = new Ext.data.Record(response.data[i]);
		}
		gridStore.removeAll();
		gridStore.add(rs);
}

 ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function change(tabPanel,newTab,currentTab){
    	var aac001 = document.all.aac001.value; 
    	if(newTab.getId()=="tab1"){
        	query1();
        }
        if(newTab.getId()=="tab2"){
        	tab="tab2"; 
        	if(aac001!=null&&aac001!=""){
        	Ext.getCmp("ac02").store.removeAll();
	          queryac02(aac001,getqueryac02Success,getqueryac02fail,null,null);
	        }
        }
        if(newTab.getId()=="tab3"){
        	tab="tab3"; 
        	if(aac001!=""&&aac001!=null){
        	   Ext.getCmp("kc51").store.removeAll();
           	   querykc51(aac001,getquerykc51Success,getMedicalInfoFail,null,null);
        	}
        }
}

function getqueryac02Success(response){
		var gridStore=Ext.getCmp("ac02").store;
       	var rs=new Array(response.data.length);
       	for(i=0;i<response.data.length;i++){
			rs[i] = new Ext.data.Record(response.data[i]);
		}
		gridStore.removeAll();
		gridStore.add(rs);
	}
function getqueryac02fail(){
		//alert("查询无记录");
}
function getquerykc51Success(response){
		var gridStore=Ext.getCmp("kc51").store;
       	var rs=new Array(response.data.length);
       	for(i=0;i<response.data.length;i++){
			rs[i] = new Ext.data.Record(response.data[i]);
		}
		gridStore.removeAll();
		gridStore.add(rs);
	}
function getMedicalInfoFail(){
		//alert("查询无记录");
}	

function querySFZ(){
  var aae135 = document.all.aae135.value; 
  if(aae135==null||aae135==""){
		alert("请输入人员完整身份证信息!");
  		return;
	}
	queryByzfz(aae135,querySFZSucc,doqueryFail,null,null);
	
}

function querySFZSucc(){
	alert("querySFZSucc");
	var aae135 = document.all.aae135.value; 
	queryac02bysfz(aae135,getqueryac02Success,doqueryFail,null,null);
}

function doqueryFail(){
	alert("查询人员信息失败!");
}	

