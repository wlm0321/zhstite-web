<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>事业单位离退休人员工资待遇调整</title>
<odin:head/>

<script type="text/javascript" src="RetiredPayAdjust.js"></script>
<script type="text/javascript" src="checkPersonInfoIsRightStub.js"></script>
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

<odin:form action="/com/insigma/siis/local/module/oldagemgmt/retiredpayadjust/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar text="导入(<U>C</U>)" handler="input" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<odin:hidden property="savedate"/>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="调整参数设定">
		   	<table width="100%"  cellpadding="0" cellspacing="0" >		   	
		   		<tr>
		   			<tags:BasicCorpInfoSimple dispWidth="230"  required="true"  selectSuccess="doSelect"  />					 		 
					<odin:dateEdit property="aae041" label="本年补发开始年月" value="201410"format="Ym"  onchange="aae041Change()"/>
				</tr>
		   </table>	
		</odin:groupBox>
	</td>	   
</tr>

<tr valign="top" id="daoru" style="display: none;">
	   <td>
			<odin:groupBox title="导入<社保编码><姓名><身份证>
			<岗位等级><按职务增加离退休费><34年9月30之前出生再增加金额><34年10月1日至39年9月30日出生再增加金额>">
			<table border="0" id="yw2" align="center" width="100%" cellpadding="0" cellspacing="0">
			   <tr>
			     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
			   </tr>			    		   
			</table>
			</odin:groupBox>
	   </td>
</tr> 

</table>


<odin:tab id="tab" width="100%"  height='330' width="780" >
	<odin:tabModel>
	       <odin:tabItem title="导入人员列表" id="tab1"></odin:tabItem>
	       <odin:tabItem title="错误人员列表" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel> 

 	    <odin:tabCont itemIndex="tab1" className="">			
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:editgrid property="list" title="导入列表" autoFill="false" width="773" height="270" sm="row">
			<odin:gridDataModel>	
		 		<odin:gridDataCol name="aac001" />
		 		<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac003" />
			  	<odin:gridDataCol name="aae135" />
			  	<odin:gridDataCol name="eic093" />
			  	<odin:gridDataCol name="zjltxf" />
				<odin:gridDataCol name="zqzj" />
				<odin:gridDataCol name="zjzj" />
				<odin:gridDataCol name="eac046 "isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn/>
		 		<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="50" hidden="true"/>
		 		<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="55"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140"/>
				<odin:gridColumn  header="岗位等级" dataIndex="eic093" width="70"/>
				<odin:gridColumn  header="按职务增加离退休费" dataIndex="zjltxf" width="100"/>
				<odin:gridColumn  header="34年9月30之前出生再增加金额" dataIndex="zqzj" width="80" />
				<odin:gridColumn  header="34年10月1日至39年9月30日出生再增加金额" dataIndex="zjzj" width="80"/>
				<odin:gridColumn  header="补发金额" dataIndex="eac046" width="80" isLast="true"/>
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
			<odin:editgrid property="list1" topBarId="myToolBar1"  title="错误列表"  width="772"  height="240" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
			  		<odin:gridDataCol name="eac001"/>
					<odin:gridDataCol name="aac003"/>
					<odin:gridDataCol name="aae135" />   
					<odin:gridDataCol name="eic093" /> 
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					<odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003" width="55"/>
			  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="140"/>
			  		<odin:gridColumn  header="岗位等级" dataIndex="eic093" width="60"/>
			  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="250" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
		</odin:editgrid>
   </odin:tabCont>	
</odin:tab>	

	<iframe id="downloadURL" height="0" width="0" src=""></iframe>	
	<odin:hidden property="saveData"/>					
	<odin:hidden property="itemsData"/>
</odin:form>
</odin:base>
</body>
</html>

