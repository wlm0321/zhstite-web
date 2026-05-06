function clear(){
	odin.reset();
}
var aac001;
function findPersonInfo(response){
     aac001=response.aac001;
	 document.all.aac001.value=aac001;
	 if(aac001!=""){
	 	getPersonChangedInfoByAac001(aac001,getPersonChangedInfoByAac001Success,null);
	 }
}
function getPersonChangedInfoByAac001Success(response){
	 //////////////////////获取修改的人员信息回调成功///////////////////////////////////////

         var ab10Store=Ext.getCmp("grid4").store;
	  	 var ab10Data=new Array(response.data.ac31Lst.length);
	  	 for(var i=0;i<response.data.ac31Lst.length;i++){
  			ab10Data[i]=new Ext.data.Record({});
  			ab10Data[i].data.aae121=response.data.ac31Lst[i].aae121;
  	        ab10Data[i].data.aae123=response.data.ac31Lst[i].aae123;
  	        ab10Data[i].data.aae124=response.data.ac31Lst[i].aae124;
          }      			
  		 ab10Store.removeAll();
  		 ab10Store.add(ab10Data);  	
    }

function save(){ 
    odin.submit(firstAuditForm,firstauditsaveSuccess,null);
    //firstauditsave(aac001,firstauditsaveSuccess,null);  
}

function firstauditsaveSuccess(response){
	 odin.alert("保存成功",doOther);
}
function doOther(){
	odin.alert("您已经做完了该业务的一审，请不要忘记二审，谢谢合作！",doreset)
	
}
function doreset(){
	odin.reset();
}
	

