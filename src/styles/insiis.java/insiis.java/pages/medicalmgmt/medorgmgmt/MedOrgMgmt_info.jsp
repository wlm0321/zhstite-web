<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>   
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构信息</title>
<odin:head/> 
</head>
 
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="medOrgMgmt_info.js"></script>
<script type="text/javascript" src="queryKf04Stub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="getPersonTypeInfoStub.js"></script>
<script type="text/javascript" src="findPersonTypeInfoStub.js"></script>
<script type="text/javascript" src="getAaz107Stub.js"></script>


<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/SaveAction.java?method=save">
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="定点医疗机构信息">
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr> 
   	<odin:hidden property="ake016" value="1"/>
   	<odin:textEdit property="akb020" label="医疗机构编号" required="true" size="15"  />
   <odin:select property="eae055" codeType="EAE055" label="省" size="12"  onchange="eae055Change"/>
   <!--  <odin:select property="aaa027" codeType="EAE056" label="市" required="true" size="12" onchange="aaa027Change"/>  --> 
     <odin:select property="aaa027" codeType="EAE056" label="市" required="true" size="12" onchange="akb020" />  
	 <odin:select property="aka101" codeType="aka101" label="等级" size="12" required="true"/>	
   </tr>
   <tr>
   	 <odin:textEdit property="aae044" label="医院名称" colspan="4" onchange="getIme1()" size="55" required="true"/>
     <odin:textEdit property="aka020" label="拼音助记码" size="15" disabled="true"/>
	 <odin:textEdit property="aka021" label="五笔助记码" size="15" disabled="true"/>
   </tr>
   <tr> 
   	 <odin:select property="akb022" codeType="akb022" label="定点机构类型" size="12" required="true" /> 
	 <odin:select property="akb023" codeType="akb023" label="类别" size="16" required="true" />  
     <odin:dateEdit property="aae030" label="开始时间" size="12" format="Y-m-d" required="true" onkeydown="doTab(this)" onblur="doTime(this)"/>
     <odin:dateEdit property="aae031" label="结束时间" size="12" format="Y-m-d" onkeydown="doTab(this)" onblur="doAae031(this)" readonly="true" />
   </tr>
   <tr>  
   	 <odin:select property="akb024" codeType="akb024" label="医院性质" size="12"  /> 
	 <odin:textEdit property="aae005" label="联系电话" size="16" /> 
     <odin:textEdit property="aae159" label="电子邮箱" size="15"/>	
     <odin:textEdit property="aae007" label="邮政编码" size="15" maxlength="6"/>	
   </tr>
   <tr>   
	 <odin:textEdit property="akf003" label="IP地址" size="15"/>
	 <odin:textEdit property="ekf010" label="服务器地址" colspan="4"  size="55"/>
	   <odin:select property="aae100" codeType="aae100" label="状态" required="true" size="12" readonly="true"/>
   </tr>
   <tr>  
	 <odin:textEdit property="aae004" label="联系人" size="15"/>
	 <odin:textEdit property="aae006" label="地址" colspan="4" size="55"/>
   </tr>
   <tr>
     <odin:select property="aaa162" codeType="aaa162" label="协议状态" required="true" size="12" readonly="true" />
     <odin:textEdit property="akb029" label="排序序号" maxlength="6" size ="16"/>
     <odin:textEdit property="aab301" label ="统筹区" size ="15"/>
     <odin:select property="akb028" codeType="akb028" label="是否可下载" size="12"  />
   	 <odin:hidden property="aaz107" />  
   </tr>
   <tr>
   	 <odin:select property="akb025" codeType="akb025" label="总额预付" size="12"  /> 
   	 <odin:textEdit property="akb027" label="铜牌号" colspan="4" size="55"  /> 
   	 <odin:select property="akb026" codeType="akb026" label="是否营利" size="12"  /> 
   </tr>
   <tr>
   	 <odin:select property="ekf005s" label="主从关系" data="['1','主医疗机构'],['2','从医疗机构']" size="12"  /> 
   	 <odin:select property="ekf005" label="主定点机构" colspan="6" codeType="AAZ107" size="84" />
   </tr>
   <tr>
	 <odin:select property="ekf004" codeType="ekf004" label="管理员"  size="12"/>
   	 <odin:textEdit property="akb030" label="类号" maxlength="10" size="16"  />
   	 <odin:textEdit property="akb031" label="尾号" maxlength="10" size="16"  /> 
   </tr>
   <tr>
   	 <odin:textarea property="aae013" label="备注" colspan="8" maxlength="500"   /> 
   </tr>
    <tr>
   	 <odin:textarea property="aae0131" label="审核备注" colspan="8" maxlength="500"  /> 
   </tr>
   <tr>
   	 <odin:textEdit property="gaa001" label="国家编码" colspan="4" size="55" />
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<table align="center" width="50%">
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa138" codeType="AAA138"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekf006" codeType="EKF006"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:editgrid  autoFill="false" property="grid1" title="开通权限列表"  height="300">
<odin:gridDataModel >
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="aaa138" />
  <odin:gridDataCol name="ekf006" />
  <odin:gridDataCol name="aae100" />
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aaz109" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select"  edited="false" codeType="EAE020" hidden="true" width="120"/>
  <odin:gridColumn  header="人群分类" dataIndex="aaa138" editor="select"  edited="false" codeType="AAA138" width="120"/>
  <odin:gridColumn  header="报销类型" dataIndex="ekf006" editor="select"  edited="false" codeType="EKF006" width="120"/>
  <odin:gridColumn  header="开通标志1" dataIndex="aae100" editor="select" codeType="AAE100" width="100" hidden="true"/>
  <odin:gridColumn  header="开通标志" dataIndex="check" gridName="grid1" editor="checkbox"  width="120" edited="false"/>
  <odin:gridColumn  header="编号" dataIndex="akb020"  hidden="true"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030" hidden="true"  />
  <odin:gridColumn  header="ID" dataIndex="aaz109" edited="number" hidden="true"  isLast="true" />
</odin:gridColumnModel>	
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>
</odin:editgrid>
</table>
</odin:form>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="保存" handler ="doSave" property="cxobj" /></td>   
    <td width="40"><odin:button text="打印" handler ="doPrint" /></td>
    <td width="40"><odin:button text="关闭" handler ="cancel" /></td>
   </tr>
</table> 
</odin:base>
<script>
	var obj = window.dialogArguments;
	Ext.onReady(function(){
		pageOnLoad();		
	});
	function pageOnLoad(){
		if(obj.aaz107!=""&&obj.aaz107!=null){
			document.all('aaa162_combo').readOnly = true
	 		odin. setComboReadOnly ('aaa162',true);
	        document.all('aae100_combo').readOnly = true
	 	    odin. setComboReadOnly ('aae100',true);
			document.all.aaz107.value = obj.aaz107;
			document.all.akb020.value = obj.akb020;
			document.all.aae044.value = obj.aae044;
			document.all.akb020.readOnly=true;
			getIme1();
			var aae030 = obj.aae030.toString();
			var bb = aae030.substring(0,4);
			var aa = aae030.substring(4,6);
			var cc = aae030.substring(6,8);
			var dd = bb+"-"+aa+"-"+cc;
		    document.all.aae030.value = dd;
		    var aae031 = obj.aae031.toString();
		    if(aae031!=""){
			var a = aae031.substring(0,4);
			var b = aae031.substring(4,6);
			var c = aae031.substring(6,8);
			var d = a+"-"+b+"-"+c;
			document.all.aae031.value = a+"-"+b+"-"+c;
			}
		    document.all.aae005.value = obj.aae005;
			document.all.aae004.value = obj.aae004;
			document.all.akf003.value = obj.akf003;
			document.all.ekf010.value = obj.ekf010;
			document.all.aae006.value = obj.aae006;
			document.all.aae159.value = obj.aae159;
			document.all.aae007.value = obj.aae007;
			document.all.aab301.value = obj.aaa027;
			document.all.akb029.value = obj.akb029;
			document.all.akb030.value = obj.akb030;
			document.all.akb031.value = obj.akb031;
			document.all.aae013.value = obj.aae013;
			document.all.gaa001.value = obj.gaa001;
			var aaz107 = obj.aaz107;
			findPersonTypeInfo(aaz107,findPersonTypeInfoSuccess,getPersonTypeInfoFail,null,null);
		}else{
			//document.all.aae030.value=new Date().format('Y-m-d');
			getPersonTypeInfo(getPersonTypeInfoSuccess,getPersonTypeInfoFail,null,null);
		}
	}
	Ext.onReady(function(){
	 	if(obj.cxobj=='1'){
   			document.getElementById("cxobj").style.display="none"; 
	 	}
		if(obj.aaz107!=""&&obj.aaz107!=null){
			odin.setSelectValue("aka101",obj.aka101);
			odin.setSelectValue("akb022",obj.akb022);
			odin.setSelectValue("akb023",obj.akb023);
			odin.setSelectValue("akb024",obj.akb024);
			odin.setSelectValue("aaa162",obj.aaa162);
			odin.setSelectValue("aaa027",obj.aaa027);
			odin.setSelectValue("ekf004",obj.ekf004);
			odin.setSelectValue("aae100",obj.aae100);
			odin.setSelectValue("akb025",obj.akb025);
			odin.setSelectValue("akb026",obj.akb026);
			odin.setSelectValue("akb028",obj.akb028);
			odin.setSelectValue("ekf005",obj.ekf005);
			if(obj.ekf005!=""&&obj.ekf005!==null&&obj.ekf005!=obj.aaz107){
				odin.setSelectValue("ekf005s","2");
			}
			else{
				odin.setSelectValue("ekf005s","1");
			}
			document.all.akb027.value=obj.akb027;
		}else{
			odin.setSelectValue("aka101","01");
			odin.setSelectValue("akb022","1");
			odin.setSelectValue("akb023","1");
			odin.setSelectValue("aaa162","1");
			odin.setSelectValue("aae100","1");
		}
});
</script>
</body>
</html>

