var records = new Array();
var del = new Array();
var m=0;

//检验组织机构代码
 function checkorg(obj)
 {
 	
 		var code = obj.value;
		code=code.replace(/\s/g, "");//去掉所有空格 
		//alert(code.length);
		
		if(code.length!='1'&&code.length!='8')
		{
			obj.value='';
			alert('长度不对（8位）');
			
		}
		else{
			if(IsOrgNumeric(code)==false&&code!='')
			{
				alert('输入数字或者大写字母');
				obj.value='';
				return false;
			}
			else
			{
				obj.value=code;
			}
		}
 
 	
 	//[a-zA-Z0-9]*
 }
 
 function Validate(obj)
{
	var objnum = obj.value;
	if(objnum=='X')
	{
		objnum=10;
	}
	if(objnum=='0')
	{
		objnum=11;	
	}
	var num=document.all.aab003_.value;
	//alert(num);
	
	//获得加权参数
	var a=new Array(3,7,9,10,5,8,4,2);
	//将num拆分到数组
	var b=new Array(num.charAt(0),num.charAt(1),num.charAt(2),num.charAt(3),
				num.charAt(4),num.charAt(5),num.charAt(6),num.charAt(7));
	
	for(var i=0;i<8;i++)//转换大写字母；
	{
		if(!(0<=b[i]&&b[i]<=9))
		{
			var bt=b[i].charCodeAt(0);
			b[i]=bt-55;//"A"的ascii码为65；
			//alert(b[i]);
		}	
	}
	//数加权
	var sum=0;
	for(var j=0;j<8;j++)
	{
		sum+=a[j]*b[j];
	}
	
	var mod=0;
	mod=sum%11;
	
	var om=parseInt(objnum)+parseInt(mod);
	
	if(om!=11)
	{
		obj.value='';
		alert("校验码有误，请重输。");
	}
	
	
}
 
 function IsOrgNumeric(oNum) 
	{ 
	 
	  var strP= /^[0-9A-Z]+.?[0-9A-Z]*$/;//判断是否是以数字或者大写字母组成的 
	  
	  if(!strP.test(oNum)) return false; 
	  else
	  return true; 
	}
	


//用于纪录保存删除参数的标记
 //////根据行政编码获取可选的镇、街道/////////
   function	getEab009()
   {
   	odin.setSelectValue("eab009",null);
   	clearEab009();
   	odin.setSelectValue("eab030",null);
   	clearEab030();
   	odin.setSelectValue("aab023",null);
   	clearAab023();
    var aab301=document.all.aab301.value;
   	odin.loadDataForSelectStore('eab009','EAB009',aab301,null,true);
   }
   //////根据镇、街道获取可选的村、社区/////////
   function getEab030()
   {
    odin.setSelectValue("eab030",null);
   	clearEab030();
   	var eab009=document.all.eab009.value;
   	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
   	
   	//////////增加镇、街道与主管部门联动功能2012年12月14日 11:49:55////////
   	odin.setSelectValue("aab023",null);
   	var store = odin.ext.getCmp("aab023_combo").store;
   	var count = store.getCount();
	for(i=0;i<count;i++){ 
		store.remove(store.getAt(0));
	}
   	odin.loadDataForSelectStore('aab023','AAB023',eab009,null,true);
   	var store = Ext.getCmp('aab023_combo').store; 
   	if (store!=null){
   		var count = store.getCount();
		if (count>0){
			var data=store.getAt(0).get('key');
			odin.setSelectValue("aab023",data);
		}else{
			odin.loadDataForSelectStore('aab023','AAB023',null,null,true);
	   		odin.setSelectValue("aab023","199");
		}
   	}else{
   		odin.loadDataForSelectStore('aab023','AAB023',null,null,true);
   		odin.setSelectValue("aab023","199");
   	}
   }
   //////根据大行业获取小行业/////////
   function getAab022()
   {
   	odin.setSelectValue("aab022",null);
   	clearAab022();
   	var eab025=document.all.eab025.value;
   	eab025=eab025+"%";
   	var str="aaa102 like ('"+eab025+"')";
   	odin.loadDataForSelectStore('aab022','AAB022',null,str,true);
   }
   /////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空行业代码小///////////
   function clearAab022()
   {
   	var store = odin.ext.getCmp("aab022_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空主管部门///////////
   function clearAab023()
   {
   	var store = odin.ext.getCmp("aab023_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
////////用于判断是否需要跳转////////////////
function changeJudge()
{
	document.all.judge.value = 1;
}
//获取单位信息///////////////
var aaz001,aab030;
function getOrgInf(response){
	var aab001=document.all.aab001.value;
	var flag=document.all.flag.value;
	//document.all.aab001.value=aab001;
	aaz001=response.data.aaz001;
	if(aab001!=""){
         findOrgInfo(aab001,getOrgInfoSuccess,getOrgInfoFail);
         getOrgAccInfo(aaz001,getOrgAccInfoSuccess,null);//单位银行账户信息
         getAea001(aaz001,getAea001Succ,null);
	}
}
function getAea001Succ(response){
	document.all.aea001.value=response.data;
}
////基本信息获取失败///////
function getOrgInfoFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInf(rs);
}
/////////根据从属单位标记来确定主单位编码和名称可编辑//////////////
/*
function changeMainOrg()
{
	var eab010 = document.all.eab010.value;
	if(eab010 == "0")
	{
	   document.all.eab012.readOnly = true;
	   document.all.aab004_zhu.readOnly = true;
	}
}
* */
/////////获取主单位名称 /////////////
/*
  function getMainOrgInfo(){
	var flag = document.all.flag.value;//隐藏域，默认为'0'用于判断基本信息修改还是核心信息修改
	if(flag != 0)//表示基本信息修改页面，进行以下操作
	  {
       var eab012 = document.all.eab012.value;
       getFatherOrgInfo(eab012,getFatherOrgInfosuccfun,null)
	  }
  	} 
  function getFatherOrgInfosuccfun(response)
  {
	document.all.aab004_zhu.value = response.data;
  }
*/
 /////////校验税号是否重复///////////////
  	function checkTaxId(){ 	
  	  var aab030=document.all.aab030.value;
  	  var aab030_=document.all.aab030_.value;
  	  if(aab030!=""){
		    if(IsNumeric(aab030)==false){
			  alert("税号为15位的数字！");
			  document.all.aab030.value=aab030_;
			  document.all.aab030.focus();
			  return false;
			} 
			if(aab030.length<15){
			  alert("税号'"+aab030+"'长度短了，税号为15位的数字！");
			  document.all.aab030.value=aab030_;
			  document.all.aab030.focus();
			  return false;		  
			}	
  	 if(aab030!=""&&aab030!=aab030_){
  	 	checkTaxid(aab030,checkTaxidSuccess,null);
  	 }
  	}
  }
  	function checkTaxidSuccess(response){ 
  	    var flag=response.data;
  	    /*
        if(flag){return true;}
        	checkAab030IsPaternityOrNot2();
        	* */
        if(!flag)
        {
	        alert("修改后的税号'"+document.all.aab030.value+"'已经存在，请确认输入的税号");
			document.all.aab030.value=document.all.aab030_.value;
	        document.all.aab030.focus(); 
			return false;		  	
        }
  	}	
  	/////////////////校验是否父子单位的税号/////////////////////////////
  	function checkAab030IsPaternityOrNot2(){	
  		var aab030=document.all.aab030.value;	
  	    checkAab030IsPaternityOrNot(aaz001,aab030,checkAab030IsPaternityOrNotSuccess,null,true,true);
  	}
  	function checkAab030IsPaternityOrNotSuccess(response){
        if(response.data){
        	return true;
        }
        alert("输入的税号已经存在，请确认输入的税号");
        document.all.aab030.value=aab030;
        document.all.aab030.focus(); 		
  	}
 //在页面中显示单位信息
 function getOrgInfoSuccess(response){
 	//alert("12345554321");
    
	document.all.aaz001.value=response.data.aaz001;//组织ID
	document.all.aab030.value=response.data.aab030;//税号
	document.all.aab030_.value=response.data.aab030;//税号
	document.all.aab004_.value=response.data.aab004;//单位名称
	document.all.aab001_.value=response.data.aab001;//单位编码
	odin.setSelectValue("aab019",response.data.aab019);//单位类型
	var aab019=document.all.aab019.value;
	odin.setSelectValue("aab020",response.data.aab020);//经济类型
	var aab020=document.all.aab020.value;
	document.all.aae006.value=response.data.aae006;//单位地址
	odin.setSelectValue("aab023",response.data.aab023);//主管部门
	document.all.aae007.value=response.data.aae007;//邮政编码
	//document.all.aab003.value=response.data.aab003;//组织机构代码
	odin.setSelectValue("aab021",response.data.aab021);//隶属关系
	odin.setSelectValue("eab029",response.data.eab029);//单位规模
	odin.setSelectValue("eab025",response.data.eab025);//所属行业(大)
	getAab022();
	odin.setSelectValue("aab022",response.data.aab022);//所属行业(小)
	odin.setSelectValue("aab301",response.data.aab301);//所属行政区
	getEab009();
	odin.setSelectValue("eab009",response.data.eab009);//所属镇、街道
	getEab030();
	odin.setSelectValue("eab030",response.data.eab030);//所属村、社区
	odin.setSelectValue("tcq001",response.data.tcq001);//统筹内外
	odin.setSelectValue("aab006",response.data.aab006);//执照种类
	document.all.aab007.value=response.data.aab007;//执照号码
	
	var aab008=response.data.aab008.toString();//发照日期
	if(response.data.aab008==""){
	    document.all.aab008.value="";
	}else{
		document.all.aab008.value=aab008.substring(0,4)+"-"+aab008.substring(4,6)+"-"+aab008.substring(6,8);
	}
	
	//document.all.aab009.value=response.data.aab009;//有效期限（年）
	var eab034=response.data.eab034.toString();//工商有效期限-开始日期
	if(response.data.eab034==""){
	    document.all.eab034.value="";
	}else{
		document.all.eab034.value=eab034.substring(0,4)+"-"+eab034.substring(4,6)+"-"+eab034.substring(6,8);
	}
	var eab035=response.data.eab035.toString();//工商有效期限-结束日期
	if(response.data.eab035==""){
	    document.all.eab035.value="";
	}else{
		document.all.eab035.value=eab035.substring(0,4)+"-"+eab035.substring(4,6)+"-"+eab035.substring(6,8);
	}
	
	document.all.aae048.value=response.data.aae048;//批准部门
	
	var aae049=response.data.aae049.toString();//批准日期
	if(response.data.aae049==""||response.data.aae049==null){
	   document.all.aae049.value="";
	}
	else{
	   document.all.aae049.value=aae049.substring(0,4)+"-"+aae049.substring(4,6)+"-"+aae049.substring(6,8);
	}
	
	document.all.aae051.value=response.data.aae051;//批准文号
	
	 var aae047=response.data.aae047.toString();//成立日期
	if(response.data.aae047==""||response.data.aae047==null){
	    document.all.aae047.value="";
	}else{
		document.all.aae047.value=aae047.substring(0,4)+"-"+aae047.substring(4,6)+"-"+aae047.substring(6,8);
	}
	
    document.all.aae045.value=response.data.aae045;//法人姓名
    document.all.aae046.value=response.data.aae046;//法人身份证
    var eac153=response.data.eac153.toString();
    var f=eac153.indexOf("-");
    if(f>-1)
    {
    	var f1=eac153.substring(0,f);
    	if(f1!=''&&f1!='null'&&f1!=null)
    		document.all.eac153_.value=f1;//区号
    	var f2=eac153.substring(f+1,eac153.length);
    	if(f2!=''&&f2!='null'&&f2!=null)
    		document.all.eac153.value=f2;//法人电话
    }
    else
    	if(eac153.length>5)
    		document.all.eac153.value=eac153;//法人电话
	    
    document.all.eac154.value=response.data.eac154;//法人手机
    
    document.all.aae004.value=response.data.aae004;//联系人姓名
    document.all.eac155.value=response.data.eac155;//所在部门
    //document.all.aae159.value=response.data.aae159;//联系人电子邮箱
    var aae005=response.data.aae005.toString();
    var l=aae005.indexOf("-");
    if(l>-1)
    {
    	var l1=aae005.substring(0,l);
    	if(l1!=null&&l1!=''&&l1!='null')
    		document.all.aae005_.value=l1;//区号
    	var l2=aae005.substring(l+1,aae005.length);
    	if(l2!=null&&l2!=''&&l2!='null')
    		document.all.aae005.value=l2;///联系人电话
    }
    else
    	if(aae005.length>5)
    		document.all.aae005.value=aae005;//联系人电话
    //get aab003 value
    
    var aab003=response.data.aab003.toString();
   // alert("back in aab003="+aab003);
   if(aab003==null||aab003==''||aab003=='null')
   {
   	document.all.aab003_.value="";
   	document.all.aab003.value="";
   }
   
   if(aab003.length!=9)
   {
   	alert("组织机构代码格式有误，\n请联系相关人员!");
   	document.all.aab003_.value="";
   	document.all.aab003.value="";
   }
   else
   {
   	document.all.aab003_.value=aab003.substring(0,8);
   	document.all.aab003.value=aab003.substring(8);
   }
    /*
		    var ta=aab003.indexOf("-");
		    if(ta>-1)
		    {
		    	
		    	var ta1=aab003.substring(0,ta);
		    	//alert("ta1="+ta1);
		    	if(ta1!=null&&ta1!=''&&ta1!='null')
		    	{
		    		document.all.aab003_.value=ta1;
		    	}
		    	var ta2=aab003.substring(ta+1,aab003.length);
		    	//alert("ta2="+ta2);
		    	if(ta2!=null&&ta2!=''&&ta2!='null')
		    	{
		    		document.all.aab003.value=ta2;
		    	}
		    }
		    else{
		    	alert("ta=-1");
			    if(aab003.length>0&&aab003.length<2)
			    {
			    	document.all.aab003.value=aab003;
			    	alert("aab003="+document.all.aab003.value);
			    	}//length is 1 then set the value to aab003;
			    else if(aab003.length>1)
			    {
			    	document.all.aab003_.value=aab003;
			   	    alert("aab003_="+document.all.aab003_.value);
			    }//length > 1 then set the value to aab003_;
			    
		    }
	*/
    document.all.eac101.value=response.data.eac101;//联系人手机
    document.all.eac150.value=response.data.eac150;//传真
	
	document.all.aab002.value=response.data.aab002;//社保登记证号
	
	var aab036=response.data.aab036.toString();//社保有效期限-开始日期
	if(response.data.aab036==""){
	    document.all.aab036.value="";
	}else{
		document.all.aab036.value=aab036.substring(0,4)+"-"+aab036.substring(4,6)+"-"+aab036.substring(6,8);
	}
	var aab036_=response.data.aab036_.toString();//社保有效期限-结束日期
	if(response.data.aab036_==""){
	    document.all.aab036_.value="";
	}else{
		document.all.aab036_.value=aab036_.substring(0,4)+"-"+aab036_.substring(4,6)+"-"+aab036_.substring(6,8);
	}
	
	odin.setSelectValue("aaa149",response.data.aaa149);//行业风险类别
	odin.setSelectValue("aaa148",response.data.aaa148);//特殊行业类别
	/*
	odin.setSelectValue("eab010",response.data.eab010);//从属单位标记
	if(response.data.eab010 == "1")
	{
	document.all.eab012.value=response.data.eab012;//主单位编码
	document.all.aab004_zhu.value=response.data.aab004_zhu;//主单位名称
	}
	else
	{
	document.all.eab012.value="";//主单位编码
	document.all.aab004_zhu.value="";//主单位名称	
	}
    */
	//单位当前状态
	var f="aaa102 = "+response.data.eab026;
	odin.loadDataForSelectStore('eab026','EAB026',null,f,true);
	odin.setSelectValue("eab026",response.data.eab026);
	//odin.reSetSelectData('eab026','');
	
	odin.setSelectValue("eab014",response.data.eab014);//单位属性
	odin.setSelectValue("eab031",response.data.eab031);//双低标志
	
	//document.all.aae013.value=response.data.aae013;//备注
	
	var date=SysParam.opym.toString();
	document.all.aae035.value=date.substr(0,4)+"-"+date.substr(4,2);//变更日期
}
//////单位银行帐户信息///////////////
function getOrgAccInfoSuccess(response){
     var ae52Store=Ext.getCmp("ae52").store;
     var ae52Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ae52Data[i]=new Ext.data.Record({});
  			if(response.data[i].eaz132=="" || response.data[i].eaz132==null)
  			    ae52Data[i].data.eaz132=1;
  			else
  			    ae52Data[i].data.eaz132=response.data[i].eaz132;
  			ae52Data[i].data.aaz001=response.data[i].aaz001;
  			ae52Data[i].data.aaz311=response.data[i].aaz311;
  			ae52Data[i].data.aaa082=response.data[i].aaa082;
  			ae52Data[i].data.aae009=response.data[i].aae009;
  			ae52Data[i].data.aae008=response.data[i].aae008;
  			ae52Data[i].data.aae010=response.data[i].aae010;
  	 }
  	 ae52Store.removeAll();
     ae52Store.add(ae52Data);
}

	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum){ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}

	//桌面清屏
	function clear(){
	    var eab014=document.all.eab014.value;
       	odin.reset();
       	odin.setSelectValue("eab014",eab014);  
	}
  	////////////////更新操作////////////////////////
   function updateOrgInfo(){    
   	 checkTaxId();
  	 odin.ext.getCmp('ae52').stopEditing();
     odin.getGridJsonData("ae52"); 
     /*
     var flag = document.all.flag.value;//隐藏域，默认为'0'用于判断基本信息修改还是核心信息修改
	 if(flag == 1)//表示核心信息修改页面，进行以下操作  
	   {
        var check=checkMainOrg();
        if(check == "true")
          {
  	       odin.alert('必须输入主单位的单位编码');
  	       document.all.eab012.focus();
          }
	   }
	   * */
     odin.submit(document.FindOrgInfoRtnForm,updateOrgInfoSuccess,null); 
    } 
    function save(){
    	var aaz001=document.all.aaz001.value;
    	if(aaz001!=null&&aaz001!='')
    		updateOrgInfo();
    	else
    	{
    		alert('请选择单位修改后再点保存');
    		clear();
    		return false;
    	}
    }
    /////////更新信息保存成功///////////
   function updateOrgInfoSuccess(){
    	document.all.aab001.disabled=false;
    	alert("保存成功");
	   	var judge = document.all.judge.value;
	   	if(judge == "0")
   		   odin.reset();
   		else
   		   odin.confirm("您修改的核心信息影响了参保关系，是否跳转到单位参保关系变更界面？",doOtherForInsure,"提示");
   }
    ///////////跳转到单位参保关系变更模块/////////////
   function doOtherForInsure(btn){
    	if(btn=="ok"){
            var aab001 = document.all.aab001_.value;
    		loadOrgPage(aab001);
    	}
    	odin.reset();
    }
    function loadOrgPage(aab001){
  	var tabs=top.main.tabs;
	var aid="44749c79a23707812ccc879f62d44667"; //模块编码，非子系统编码 	   
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
    odin.loadPageInTab("44749c79a23707812ccc879f62d44667","/pages/organizationmgmt/insurealter/OpenInsureAlterAction.do?orgid="+aab001+"",false,"");
    }
 	////////////////判断主从单位///////////////////////////
 	/*
  function checkMainOrg()	{
  	var eab010=document.all.eab010.value;
  	if(eab010 == "1")
  	    return true;
  	else
  	{
  	    document.all.eab012.disabled=true;
  	    document.all.aab004_zhu.disabled=true;
  	    return false;
  	}
  	}
  	* */
  	////身份证校验/////////////////
  	function checkId(){
  	    var StrNumber=document.all.aae046.value;
		//公民身份号码是特征组合码，
		//排列顺序从左至右依次为：六位数字地址码，八位数字出生日期码，三位数字顺序码和一位数字校验码
		
		//身份证号码长度判断
		if(StrNumber.length<15||StrNumber.length==16||StrNumber.length==17||StrNumber.length>18)
		{
		alert("填写的身份证号码长度不正确，请重新填写!");
		document.all.aae046.value='';
		return false;
		}
		//身份证号码最后一位可能是超过100岁老年人的X.X也可以代表是阿拉伯数字10的意思
		//所以排除掉最后一位数字进行数字格式测试，最后一位数字有最后一位数字的算法
		
		var Ai;
		if(StrNumber.length==18)
		{
		Ai = StrNumber.substring(0,17);
		}
		else
		{
		Ai =StrNumber.substring(0,6)+"19"+StrNumber.substring(6,9);
		}
		//调用数字判断函数IsNumeric()
		if(IsNumeric(Ai)==false)
		{
		alert("身份证号码数字字符串不正确，请重新填写!");
		document.all.aae046.value='';
		return false;
		}
		checkIdCard(StrNumber,checkIdCardSuccess,null);
	}
	function checkIdCardSuccess(response){
	    if(response.data=="Error"){
	      alert("身份证的格式不正确，请修改！");
		  document.all.aae046.value='';
	      return false;
        }else{
          document.all.aae046.value=response.data;
        }
	}
  function stop(){
  	 odin.reset();
  	}
  	//校验执照号码是否是数字
  function checkAab007(){
	var aab007 = document.all.aab007.value;
	aab007=aab007.replace(/\s/g, "");//去掉所有空格
	if(aab007 != null){
		if(!IsNumeric(aab007)){
			odin.alert("执照号码输入错误,不允许出现非数字字符!");
			document.all.aab007.value="";
			return false;
		}
	}
}
/////////////添加银行帐户////////////
 function doAdd(){
    	odin.addGridRowData('ae52',{eaz132:1,aaz001:0,aaa082:'',aaz311:0,aae009:'',aae008:'',aae010:''});  
    	canSave=false;
 }
 /////////////修改银行账户///////////
 /*
 function doChanged()
 {
 	var data = new Array(1);
 	var records;
 	records=doChange();
    data[0]=records[0];
    alert(data[0].data.eaz132);
    var k=odin.ext.getCmp('ae52').store.indexOf(records[0]);
    
    alert(k);
 }
 * */
 ////////////获取修改前的单元格的数据///////////
 /*
 function doChange(){
 	var grid=Ext.getCmp('ae52').store;
    var records = odin.ext.getCmp('ae52').getSelectionModel().getSelections();
    return records;
 }
 * */
/////////////////////减少一行银行账号////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
    	var grid=Ext.getCmp('ae52').store;
    	var records = odin.ext.getCmp('ae52').getSelectionModel().getSelections();
	    del[m]=records[0].get('aaz311');
	    m=m+1;
	    document.all.delData.value=odin.encode(del);
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}         
	}  	
        /////////////////////////单位编码上放焦点//////////////////////////////////////	
    function OrgNameFocus(){
        document.all.aab001.focus();
    }
//////////////校验银行帐户信息///////////////////   
 function check(e){
    var grid = e.grid;
    var record = e.record;
    var field = e.field;
    var originalValue = e.originalValue;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var sel_data;
    if (odin.cueSelectArrayData.length > 0) {
	    eval("window." + field + "_select = odin.cueSelectArrayData; ");
    }
    if(eval("window."+field+"_select")){
          sel_data  = eval(field+"_select");
          for(i=0;i<sel_data.length;i++){
              if(sel_data[i][1] == value){
                  grid.store.getAt(row).set(field,sel_data[i][0]);
              }
          }
    }  
    var rowData=grid.store.getAt(row);
    var aae010=rowData.get('aae010');
    var aaa082=rowData.get('aaa082');
    var aae009=rowData.get('aae009');
    if(aaa082==""){
     odin.alert("请输入银行帐户用途");
    }
 }
 
 
   //////////////////校验发照日期/////////////////////////
	function checkAab008(obj){
       var aab008=obj.value;
		aab008=aab008.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var date=SysParam.sysdate;
	    var year=date.getYear();
	    var month=date.getMonth()+1;
	    var day=date.getDate();
       if(aab008!=""&&aab008!=null){
	       if(aab008.length<8){
	          alert("发照日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.aab008.value="";
	          return false;
	       }
	        if(month<10){
		          month="0"+month;
		       }
		       if(day<10){
		          day="0"+day;
		       }
		       var dateValue=year+""+month+""+day;
		       if((aab008-dateValue>0)==true){
		          alert("成立日期不能大于当前日期！");
		          document.all.aab008.value="";
		          return;
		       }
	       /*
	        if((aab008-aab050>0)==true){
	          alert("发照日期不能大于参保日期！");
	          document.all.aab008.value="";
	          return false;
	       }*/
		doChangeDate(obj);
		document.all.eab034.value=obj.value;
	   }     
    }
    //////////////////校验批准日期/////////////////////////
    function checkAae049(obj){
       var aae049=document.all.aae049.value;
		aae049=aae049.replace(/\s|\-/g, "");//去掉所有空格及"-"
       //var aab050=document.all.aab050.value;
		//aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(aae049!=""&&obj!=null){
	       if(aae049.length<8){
	          alert("批准日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.aae049.value="";
	          return false;
	       }
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       /*
	       if((aae049-aab050>0)==true){
	          alert("批准日期不能大于参保日期！");
	          document.all.aae049.value="";
	          return false;
	       }    */
	       if((aae049-dateValue>0)==true){
	          alert("批准日期不能大于当前日期！");
	          document.all.aae049.value="";
	          return false;
	       } 
	       doChangeDate(obj);  
       }  
    }
    ///////////////工商有效期-开始年月
    function checkEab034(obj)
    {
    	var eab034 = obj.value;
		eab034=eab034.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(eab034!=''&&eab034!=null)
	    {
	       if(eab034.length<8){
	          alert("工商登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab034.value="";
	          return false;
	       }
	    }
    	doChangeDate(obj);
    }
    /////////////工商有效期-结束年月
    function checkEab035(obj)
    {
    	var eab034 = document.all.eab034.value;
    	if(eab034==''||eab034==null)
    	{
    		alert('请先输入工商登记证有效期开始日期');
    		document.all.eab035.value='';
    		return false;
    	}
		eab034=eab034.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	var eab035 = obj.value;
		eab035=eab035.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(eab035!=''&&eab035!=null)
	    {
	       if(eab035.length<8){
	          alert("工商登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab035.value='';
	          return false;
	       }
	       if((eab035-eab034<0)==true)
	       {
	       		alert('工商登记证有效期结束日期不能小于开始日期');
	       		document.all.eab035.value='';
	       		return false;
	       }
	    }
    	doChangeDate(obj);
    }
    /*
     //////////////////校验开工日期/////////////////////////
    function checkelb001(obj){
       var elb001=document.all.elb001.value;
       document.all.elb002.value="";
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
     
       if(elb001!=""&&obj!=null){
	       if(elb001.length<8){
	          alert("开工日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.elb001.value="";
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           elb001=elb001.substr(0,4)+""+elb001.substr(5,2)+""+elb001.substr(8,2);
	       }
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       if((elb001-dateValue<0)==true){
	          alert("开工日期早于当前日期！");
	          document.all.elb001.value="";
	          return false;
	       }     
	     doChangeDate(obj);
	   }     
    }
    
     //////////////////校验竣工日期/////////////////////////
    function checkelb002(obj){
       var elb001=document.all.elb001.value;
       var elb002=document.all.elb002.value;
       if(elb001==""||elb001==null){
          alert("请先输入开工日期");
          document.all.elb001.focus();
          return;
       }
      
       var date=SysParam.sysdate;
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();       
       elb001=elb001.substr(0,4)+""+elb001.substr(5,2)+""+elb001.substr(8,2);
       if(elb002!=""&&obj!=null){
	       if(elb002.length<8){
	          alert("竣工日期格式不对，手动输时正确的格式为『19841028』！");
	          document.all.elb002.value="";
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           elb002=elb002.substr(0,4)+""+elb002.substr(5,2)+""+elb002.substr(8,2);
	       }       
	       if(month<10){
	          month="0"+month;
	       }
	       if(day<10){
	          day="0"+day;
	       }
	       var dateValue=year+""+month+""+day;
	       if((elb002-elb001<0)==true){
	          alert("竣工日期不能早于开工日期！");
	          document.all.elb002.value="";
	          return false;
	       }    
	      
	       
	      doChangeDate(obj);
       }  
    }
    */
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		/*
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);
		if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
		}else{
			date = Date.parseDate(obj.value,'Y-m-d');
		}
		* */
		obj.value = date.format('Y-m-d');
    }
    /////////////////////校验成立日期///////////////////////
    ////////////////校验人员的成立日期/////////////// 
       function checkAae047(obj){
	       var aae047=document.all.aae047.value;
			aae047=aae047.replace(/\s|\-/g, "");//去掉所有空格及"-"
	       //var aab050=document.all.aab050.value;
			//aab050=aab050.replace(/\s|\-/g, "");//去掉所有空格及"-"
	       var date=SysParam.sysdate;
	       var year=date.getYear();
	       var month=date.getMonth()+1;
	       var day=date.getDate();  
	       if(aae047!=""&&obj!=null){
		       if(aae047.length<8){
		          alert("成立日期格式过短，手动输时正确的格式为『19841028』！");
		          document.all.aae047.value="";
		          return false;
		       }
		       if(month<10){
		          month="0"+month;
		       }
		       if(day<10){
		          day="0"+day;
		       }
		       var dateValue=year+""+month+""+day;   
		       if((aae047-dateValue>0)==true){
		          alert("成立日期不能大于当前日期！");
		          document.all.aae047.value="";
		          return;
		       }/*
		       if((aae047-aab050>0)==true){
		          alert("成立日期不能大于参保日期！");
		          document.all.aae047.value="";
		          return;
		       }*/
		       doChangeDate(obj);
	       }    
    }

    ///////////邮编校验/////////////
   function checkAae007(){
       var aae007=document.all.aae007.value;
       aae007=aae007.replace(/\s/g, "");//去掉所有空格
       if(aae007!='')
       {
       if(!IsNumeric(aae007)){
             alert("请输入正确的邮编为６位数字");
             document.all.aae007.value="";
             return false;
       }
       }
   }
     ///////////////有效期-开始年月
     /*
    function checkEab034(obj)
    {
    	var eab034 = obj.value;
	    if(eab034!=''&&eab034!=null)
	    {
	       if(eab034.length<8){
	          alert("工商登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab034.value="";
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           eab034=eab034.substr(0,4)+""+eab034.substr(5,2)+""+eab034.substr(8,2);
	       }
	    }
    	doChangeDate(obj);
    }
    * */
    /////////////有效期-结束年月
    /*
    function checkEab035(obj)
    {
    	var eab034 = document.all.eab034.value;
    	if(eab034==''||eab034==null)
    	{
    		alert('请先输入工商登记证有效期开始日期');
    		document.all.eab035.value='';
    		return false;
    	}
    	eab034 = eab034.substr(0,4)+""+eab034.substr(5,2)+""+eab034.substr(8,2);
    	var eab035 = obj.value;
	    if(eab035!=''&&eab035!=null)
	    {
	       if(eab035.length<8){
	          alert("工商登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.eab035.value='';
	          return false;
	       }
	       if(obj.value.indexOf("-")>-1){
	           eab035=eab035.substr(0,4)+""+eab035.substr(5,2)+""+eab035.substr(8,2);
	       }
	       if((eab035-eab034<0)==true)
	       {
	       		alert('有效期结束日期不能小于开始日期');
	       		document.all.eab035.value='';
	       		return false;
	       }
	    }
    	doChangeDate(obj);
    }
    * */
    /////判断区号
	function checkCode(obj)
	{
		var code = obj.value;
		code=code.replace(/\s/g, "");//去掉所有空格
		if(IsNumeric(code)==false&&code!='')
		{
			alert('区号全部为数字，请重新输入');
			obj.value='';
			return false;
		}
		else
			obj.value=code;
	}
   	////////////判断固话号码//////////////////////////
	function isPhoneNumber(obj)
	 {
	 	var phone = obj.value;
	 	if(phone!=''&&phone!=null)
	 	{
		 	var flag = false;   
	        var reg0 =  /^(([0\+]\d{2,3}-)?(0\d{2,3})-)?(\d{7,8})(-(\d{3,}))?$/;   //判断固话
	        if (reg0.test(phone))
	        	flag=true;
	        if(!flag){
	            alert("电话格式不对(例:0573－88305978)");
	            obj.value='';
	            return false;
	        }
	 	}
	}
	////////////////判断手机号码//////////////////////
	function isMobile(obj)
	{
		var phone = obj.value;
	 	if(phone!=''&&phone!=null)
	 	{
			var phone2="";
			phone=phone.replace(/\s/g, "");//去掉所有空格
			phone=phone.replace(/\，/g, ",");//所有中文输入法的逗号换成英文输入法的逗号
			var str=new Array();
			str=phone.split(",");
			var phone2='';
			var s='手机号：';
			var b=0;
			for(var i=0;i<str.length;i++)
			{
				var flag=checkMobile(str[i]);
				if(flag==true)
				{
					phone2+=str[i];
					if(i<str.length-1)
						phone2+=',';
				}
				else
				{
					if(str[i]!='')
					{
						s+=str[i]+'，';
						b++;
					}
					if(i>0)
						phone2=phone2.replace(/\,*$/,'');
				}
			}
			if(b!=0)
				alert(s+'格式错误，请重新确认');
			obj.value=phone2;
	 	}
	}
	////判断是否是一个手机号码
	function checkMobile(obj)
	{
		var flag = false;
	     var reg1 =/^(13[0-9]|14[579]|15[0-3,5-9]|16[6]|17[0135678]|18[0-9]|19[89])\d{8}$/;//判断手机
	    if (reg1.test(obj))
	        flag=true;
		return flag;
	}
	/////判断传真号/////////////
	function checkTax()
	{
		var eac150=document.all.eac150.value;
		var pattern =/^(([0\+]\d{2,3}-)?(0\d{2,3})-)(\d{7,8})(-(\d{3,}))?$/;
		if(eac150!=""&&eac150!=null)
		{
			if(!pattern.exec(eac150))
			{
				alert('请输入正确的传真号码:格式为国家代码(2到3位)-区号(2到3位)-电话号码(7到8位)-分机号(3位)"');
				document.all.eac150.value="";
			}
		}
	}
   /////////////根据行业获取行业风险类别///////////////////
    function getAaa149(){
       var aab022=document.all.aab022.value;
       if(aab022!=""){
          getAaa149ByAab022(aab022,getAaa149Success,getAaa149Fail);
       }
    }
    function getAaa149Success(response){
       odin.setSelectValue("aaa149",response.data);
    }
    function getAaa149Fail(response){
       odin.showErrorMessage(response);
    }
    
    	////////////判断电话号码//////////////////////////
  	function checkTelephone()
	 {
		 var i,j,strTemp;
		 var TEL=document.all.aae005.value;
		 strTemp="0123456789-－()#";
		 if(TEL!='')
		 {
			if(TEL.length<11)
			{
				alert("电话格式不对(例:13588445907 0571－88305978)");
			    document.all.aae005.value="";
			    return false;
			}
			 for (i=0;i<TEL.length;i++)
			 {
				j=strTemp.indexOf(TEL.charAt(i)); 
				if (j==-1)
				{
					alert("电话格式不对(例:13588445907 0571－88305978)");
					document.all.aae005.value="";
					return false;
				}
			 }
			 return true;
		 }
	}
	function query(){}
	function compute(){}
	//////////检验单位编码////////////////
	function checkAab001(){
		var aab001_=document.all.aab001_.value;
		if(aab001_!='')
		{
        if(!IsNumeric(aab001_)){
             alert("单位编码为数字，请重新输入");
             document.all.aab001_.value="";
             return false;
        }
        var aab001=document.all.aab001.value;
        if(aab001_ != aab001)
			checkAab001IsExistOrNot(aab001_,checkAab001IsExistOrNotSucc,null,true,true);
		}
	}
	function checkAab001IsExistOrNotSucc(response){
    	var s=response.data;
    	if(s!=null)
    		document.all.aab001_.value=s;
    	else
    	{
    		alert('修改后的单位编码已存在，请重新输入');
    		document.all.aab001_.value='';
    		document.all.aab001_.focus();
    	}
	}
	function inprint()
	{   
		
		var aaz001=document.all.aaz001.value;
		var aab036=document.all.aab036.value;//社保登记证有效开始日期
		aab036=aab036.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aab037=document.all.aab036_.value;//社保登记证有效结束日期
		aab037=aab037.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aab036==null||aab036==''){
			alert("社保登记证有效开始日期不能为空");
			return false;
		}
		if(aaz001!=null&&aaz001!=''){
			odin.billPrint("JX01010100","","AAZ001 "+aaz001,true);
    		odin.billPrint("JX01010006","","AAZ001 "+aaz001+" aab036 "+aab036+" aab037 "+aab037,true);
    		odin.billPrint("JX01010005","","AAZ001 "+aaz001+" aab036 "+aab036+" aab037 "+aab037,true);
		}
		else 
		{
			alert('请选择单位再打印');
			return false;
		}
	}
	 ///////////////社保有效期-开始年月
    function checkAab036(obj)
    {
    	var aab036 = obj.value;
		aab036=aab036.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(aab036!=''&&aab036!=null)
	    {
	       if(aab036.length<8){
	          alert("社保登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.aab036.value="";
	          return false;
	       }
	    }
    	doChangeDate(obj);
    	getOneDayBefore(aab036,getOneDayBeforeSuccess,null);
    }
    function getOneDayBeforeSuccess(response)
    {
    	var aab036_=response.data;
    	var date = Date.parseDate(aab036_,'Ymd');
    	document.all.aab036_.value=date.format('Y-m-d');
    }
    /////////////社保有效期-结束年月
    function checkAab036_(obj)
    {
    	var aab036 = document.all.aab036.value;
    	if(aab036==''||aab036==null)
    	{
    		alert('请先输入社保登记证有效期开始日期');
    		document.all.aab036_.value='';
    		return false;
    	}
		aab036=aab036.replace(/\s|\-/g, "");//去掉所有空格及"-"
    	var aab036_ = obj.value;
		aab036_=aab036_.replace(/\s|\-/g, "");//去掉所有空格及"-"
	    if(aab036_!=''&&aab036_!=null)
	    {
	       if(aab036_.length<8){
	          alert("社保登记证有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
	          document.all.aab036_.value='';
	          return false;
	       }
	       if((aab036_-aab036<0)==true)
	       {
	       		alert('社保登记证有效期结束日期不能小于开始日期');
	       		document.all.aab036_.value='';
	       		return false;
	       }
	    }
    	doChangeDate(obj);
    }
	
	

