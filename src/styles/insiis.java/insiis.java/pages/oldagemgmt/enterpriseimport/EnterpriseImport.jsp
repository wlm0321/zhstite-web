<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>企业人员银行对比</title>
<odin:head/>
<script type="text/javascript" src="EnterpriseImport.js"></script>
<script type="text/javascript" src="checkInfoIsRightStub.js"></script>
<script type="text/javascript" src="findpersonStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/enterpriseimport/SaveAction.do?method=save" method="post">
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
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

<table width="100%" align="center" >  
				<tr>
					<td>
						<odin:groupBox >
						<table width="100%"  cellpadding="0" cellspacing="0" >
						<odin:tabLayOut/>  
						   <tr>					  		
									<tags:BasicCorpInfoSimple   selectSuccess="doSelect"      dispWidth="540"  required="true"   /> 	
						   </tr>	    		   			    		   
						</table>
						</odin:groupBox>
				   </td>	
				</tr>    
				<tr valign="top">
				   <td>
						<odin:groupBox title="账户导入(比对格式<姓名><身份证> )" >
						<table border="0" align="center" width="100%"   cellpadding="0" cellspacing="0"  id="aaaaa" style="display: none;">
						   <tr>
						     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
						   </tr>			    		   
						</table>
						</odin:groupBox>
				   </td>
				</tr> 	
			<odin:hidden property="saveData"/>	      
</table>
			<odin:editgrid property="list2" title="本月单位新增人员列表" width="780" height="300"  autoFill="false" beforeedit="doReady" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="aac001"/>	
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135"/> 		
					<odin:gridDataCol name="aae008"/> 	
					<odin:gridDataCol name="aae010"/> 
					<odin:gridDataCol name="aae006"/> 	
					<odin:gridDataCol name="aae007"/> 
					<odin:gridDataCol name="eab009"/> 	
					<odin:gridDataCol name="aae005"  isLast="true"/> 					
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="人员内码"  dataIndex="aac001" width="100" hidden="true"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"   edited="false"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="60"   edited="false"/>	
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"  edited="false"/>
			  		<odin:gridColumn  header="银行行号" dataIndex="aae008" width="80"    codeType="aae008"  editor="select"   edited="false"/>
			  		<odin:gridColumn  header="银行账号" dataIndex="aae010" width="100"   edited="false"/>
			  		<odin:gridColumn  header="地址" 		dataIndex="aae006" width="100"   edited="false"/>
			  		<odin:gridColumn  header="邮政编码" dataIndex="aae007" width="80"   edited="false"/>
			  		<odin:gridColumn  header="街道" dataIndex="eab009" width="80"   codeType="eab009"  editor="select"  edited="false"/>
			  		<odin:gridColumn  header="联系电话" dataIndex="aae005" width="80"  isLast="true"    edited="false"/>			  		
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
			</odin:editgrid>



<odin:tab id="tab" width="100%"   height='390'  width="780"   tabchange="beforeTabChange">
<odin:gridSelectColJs name="aae008" codeType="aae008" />
<odin:gridSelectColJs name="eab009" codeType="eab009" />
 	<odin:tabModel>
       <odin:tabItem title="人员列表" id="tab1"></odin:tabItem>
       <odin:tabItem title="错误列表" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>  
   <odin:tabCont itemIndex="tab1" className="">					   		
			<odin:editgrid property="list" title="人员列表" width="780" height="300"  autoFill="false" beforeedit="doReady" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" />
					<odin:gridDataCol name="aac001"/>	
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aaz159" /> 
					<odin:gridDataCol name="aae135"/> 		
					<odin:gridDataCol name="aae008"/> 	
					<odin:gridDataCol name="aae010"/> 	
					<odin:gridDataCol name="aae006"/> 	
					<odin:gridDataCol name="aae007"/> 
					<odin:gridDataCol name="eab009"/> 	
					<odin:gridDataCol name="aae005"  isLast="true"/> 					
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true" width="25"/>
					<odin:gridColumn  header="人员内码"  dataIndex="aac001" width="100" hidden="true"/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="100"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
			  		<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159"  hidden="true"/>  		
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="100" />
			  		<odin:gridColumn  header="银行行号" dataIndex="aae008" width="100"    codeType="aae008"  editor="select" />
			  		<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="100" />
			  		<odin:gridColumn  header="地址" 		dataIndex="aae006" width="100" />
			  		<odin:gridColumn  header="邮政编码" dataIndex="aae007" width="50" />
			  		<odin:gridColumn  header="街道" dataIndex="eab009" width="100"    codeType="eab009"  editor="select" />
			  		<odin:gridColumn  header="联系电话" dataIndex="aae005" width="50"  isLast="true"/>			  		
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
			<odin:editgrid property="list1" topBarId="myToolBar1" title="错误列表"  width="780"  height="300" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />   				
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="120"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="180"/>
			  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="170" isLast="true" />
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
<iframe id="downloadURL" height="0" width="0" src=""></iframe>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

