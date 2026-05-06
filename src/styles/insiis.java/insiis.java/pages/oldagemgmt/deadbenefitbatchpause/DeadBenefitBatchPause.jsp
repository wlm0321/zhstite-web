<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>死亡人员待遇批量暂停</title>
<odin:head/>

<script type="text/javascript" src="DeadBenefitBatchPause.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/deadbenefitbatchpause/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="下载模板"  handler="otpExcel" />
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>

<table width="100%" align="center">
	<tr>
	   <td>
			<odin:groupBox title="盘片格式<姓名> <性别><死亡日期><公民身份证> <居委会><户主姓名><街路巷><门楼详址><联系电话><受理时间><死亡年龄>">
			<table  border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
			   </tr>			    		   
			</table>
			</odin:groupBox>
	   </td>
	</tr> 
	
<odin:hidden property="saveData"/>
<odin:hidden property="param1"/>
	      
</table>

<odin:tab id="tab"   width="98%" height="460"   tabchange="beforeTabChange">

 	<odin:tabModel>
       <odin:tabItem title="死亡名单列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">	



<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>

<odin:gridSelectColJs name="eae003" codeType="eae003" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="aae116" codeType="aae116" ></odin:gridSelectColJs> 
<odin:gridSelectColJs name="street" codeType="eab009" ></odin:gridSelectColJs> 

<odin:editgrid property="list" topBarId="myToolBar2" title="死亡名单列表"  width="740" height="360"  beforeedit="doReady" sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />	
 		<odin:gridDataCol name="aac001" />
 		<odin:gridDataCol name="eae003" />
 		<odin:gridDataCol name="eae007" />
 		<odin:gridDataCol name="aab001" />
 		<odin:gridDataCol name="company" />
		<odin:gridDataCol name="id" />
	  	<odin:gridDataCol name="num"/>
	  	<odin:gridDataCol name="name"/>
	  	<odin:gridDataCol name="tel"/>
	  	<odin:gridDataCol name="aae116"/>
	  	<odin:gridDataCol name="street"/>
	  	<odin:gridDataCol name="address"/>
	  		 
	  	<odin:gridDataCol name="county"/>
	  	  	
	  	<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac004" />
		<odin:gridDataCol name="aic335"/>
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="aac031"/>
		<odin:gridDataCol name="eac014" />
		<odin:gridDataCol name="aac032"/>
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aae005"/>
		<odin:gridDataCol name="aic340" />
		<odin:gridDataCol name="aac030"  isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
		<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>	
 		<odin:gridColumn  header="待遇类别"  dataIndex="eae003" width="50" hidden="true"/>
 		<odin:gridColumn  header="待遇开始时间"  dataIndex="eae007" width="50" hidden="true"/>		
 		<odin:gridColumn  header="单位编码"  dataIndex="aab001" width="50"/>
 		<odin:gridColumn  header="单位"  dataIndex="company" width="100"/>
		<odin:gridColumn  header="社保身份证" dataIndex="id" width="55"/>
		<odin:gridColumn  header="手册编号" dataIndex="num" width="50"/>
		<odin:gridColumn  header="社保姓名" dataIndex="name" width="55"/>
		<odin:gridColumn  header="电话" dataIndex="tel"  width="55"/>
		<odin:gridColumn  header="发放状态" dataIndex="aae116" width="55"  codeType="aae116"  editor="select"/>
		<odin:gridColumn  header="街道" dataIndex="street" width="55"  codeType="eab009"  editor="select"/>
		<odin:gridColumn  header="地址" dataIndex="address" width="55"/>
		
		<odin:gridColumn  header=" " dataIndex="county" width="55"/>
		
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
		<odin:gridColumn  header="性别" dataIndex="aac004" width="55"/>
		<odin:gridColumn  header="死亡日期" dataIndex="aic335" width="55"/>
		<odin:gridColumn  header="公民身份证" dataIndex="aae135" width="55"/>
		<odin:gridColumn  header="居委会" dataIndex="aac031" width="55"/>	
		<odin:gridColumn  header="户主姓名" dataIndex="eac014" width="55"/>
		<odin:gridColumn  header="街路巷" dataIndex="aac032" width="55"/>
		<odin:gridColumn  header="门楼祥址" dataIndex="aae006" width="55"/>
		<odin:gridColumn  header="联系电话" dataIndex="aae005" width="55"/>
		<odin:gridColumn  header="受理时间" dataIndex="aic340" width="55"/>
		<odin:gridColumn  header="死亡年龄" dataIndex="aac030" width="55"   isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>
</odin:tabCont>

 <odin:tabCont itemIndex="tab2" className="">

<odin:toolBar property="myToolBar1">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>


<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表"  width="740" height="360"  sm="row">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac004" />
		<odin:gridDataCol name="aic335"/>
		<odin:gridDataCol name="aae135" />
		<odin:gridDataCol name="aac031"/>
		<odin:gridDataCol name="eac014" />
		<odin:gridDataCol name="aac032"/>
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aae005"/>
		<odin:gridDataCol name="aic340" />
		<odin:gridDataCol name="aac030"/>
		<odin:gridDataCol name="errorMessage" isLast="true"/> 
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>
  		<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
		<odin:gridColumn  header="性别" dataIndex="aac004" width="55"/>
		<odin:gridColumn  header="死亡日期" dataIndex="aic335" width="55"/>
		<odin:gridColumn  header="公民身份证" dataIndex="aae135" width="55"/>
		<odin:gridColumn  header="居委会" dataIndex="aac031" width="55"/>	
		<odin:gridColumn  header="户主姓名" dataIndex="eac014" width="55"/>
		<odin:gridColumn  header="街路巷" dataIndex="aac032" width="55"/>
		<odin:gridColumn  header="门楼祥址" dataIndex="aae006" width="55"/>
		<odin:gridColumn  header="联系电话" dataIndex="aae005" width="55"/>
		<odin:gridColumn  header="受理时间" dataIndex="aic340" width="55"/>
		<odin:gridColumn  header="死亡年龄" dataIndex="aac030" width="55"   />
  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="470" isLast="true" />
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
        	data:[]       
    	}
	</odin:gridJsonData>		
</odin:editgrid>
</odin:tabCont>
</odin:tab>	
</odin:form>

<script>
	Ext.onReady(function(){		
		document.all.param1.value=MDParam.param1;
	});
</script>
<iframe id="downloadURL" height="0" width="0" src=""></iframe>
</odin:base>
</body>
</html>

