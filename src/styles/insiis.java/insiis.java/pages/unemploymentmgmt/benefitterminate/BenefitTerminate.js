
function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}


	function doSelect(record){
		document.all.aac001.value = record.aac001;
		var aac001 = record.aac001;
		canChange(aac001,canChangeSuccess,doFail);
    }
	
	function canChangeSuccess(response){
		document.all.aaz001.value = response.data.aaz001;
		document.all.aaz159.value = response.data.aaz159;
		document.all.eab036.value = response.data.eab036;
		document.all.ejc001.value = response.data.ejc001;
		document.all.ajc059.value = response.data.ajc059;
		document.all.eac061.value = response.data.eac061;
		document.all.ajc097.value = response.data.ajc097;
		
	    var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
	     
	    var benefitListStore1=Ext.getCmp("list1").store;
    	var rs1=new Array(response.data.list1.length);
  		for(i=0;i<response.data.list1.length;i++){
    		rs1[i] = new Ext.data.Record(response.data.list1[i]);
    	}
		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	 
	    
	}
	
	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}   
	
	
	
//str前后的空格除去
function trim(str)
{
    var returnstr="";
    if(str == "")
       return "";
    var i = 0;
    for(i = 0;i<str.length;i++)
    {
        if(str.charAt(i) == ' ')
        {
            continue;
         }
        break;
    }
	//str = "" + str;
    str = str.substring(i,str.length);
    if(str =="")
       return "";
    for(i=str.length-1;i>=0;i--)
    {
        if(str.charAt(i)==' ')
        {
            continue;
         }
         break;
     }
     returnstr = str.substring(0,i+1);
     return returnstr;
}
	//check empty
function isEmpty(e){
 var newString  = trim(e);
 if(newString==null||newString=="")
   return true;
 else
   return false;
}

    function check(){
      if(isEmpty(document.all.aac001.value)){
       alert("请选择失业人员信息");
       return false;
      }     
      if(isEmpty(document.all.eac060.value)){
       alert("终止原因不能为空");
       return false;
      }      
	   return true;
    }	

	/*
	保存
	
	*/
	function save()
	{

		document.all.eac061.value =parseInt(new String(document.all.eac061t.value).substr(0,4)+new String(document.all.eac061t.value).substr(5,2));
	

       if(check()){
	 	odin.submit(document.BenefitTerminateForm,doSuccess,doFail);
	 	}
	}
	
	function doSuccess(response){
		var aaz002 = response.data;
		alert("保存成功");	
		if(confirm("是否打印“失业保险金中断证明书”")){
			odin.billPrint("JX02010028",""," YWRZID "+aaz002,true);
		}
		odin.reset();
	}
	
	
	function refresh()
	{
		odin.reset();
	}
    function doReset(){
    	odin.reset();
    }	
function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}
	
 
 function query(){}
function clear(){}
function compute(){}

