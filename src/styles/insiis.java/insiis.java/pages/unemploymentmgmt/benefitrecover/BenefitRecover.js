	/**
	 * 模块名称:失业待遇恢复
	 * 作者 ：王义红
	 * 时间:2008-3-18
	 *功能:检查能否享受该待遇，录入暂停信息
	 */
	
	/**
	检索能否享受待遇
	*/
	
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
       alert("暂停原因不能为空");
       return false;
      }      
	   return true;
    }	

	/*
	保存
	
	*/
	function save()
	{
       if(check()){
	 	odin.submit(document.BenefitRecoverForm,doSuccess,doFail);
	 	}
	}
	/*
	提交数据并保存,审批成功
	
	*/
	function doSuccess()
	{
		alert("恢复成功");
		odin.reset();
	}
	/*
	刷新
	*/
	function refresh()
	{
		odin.reset();
	}
    function doReset(){
    	odin.reset();
    }	
	/*
	享受待遇
	*/
	function canChangeSuccess(response){

     
		 document.all.ajc151.value= response.data.ajc151;//本次核定失业金
		 document.all.ajc076.value= response.data.ajc076;//本次核定医疗补助金
		 document.all.ajc097.value= response.data.ajc097;//本次核定享受月数
		 document.all.eae007.value=response.data.eae007;
	     document.all.eae008.value=response.data.eae008;
	     document.all.eac061.value=response.data.eac061;
	}
	/*
	校验失败
	*/
	function doFail(response)
	{
		odin.showErrorMessage(response);
		odin.reset();
	}   	
	function doSelect(record){

		document.all.aac001.value = record.aac001;
		var aac001 = record.aac001;
		canChange(aac001,canChangeSuccess,doFail);
			     
    }
 
 function query(){}
function clear(){}
function compute(){}

