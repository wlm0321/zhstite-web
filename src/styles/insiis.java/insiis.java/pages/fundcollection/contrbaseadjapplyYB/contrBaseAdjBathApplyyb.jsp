<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>职工缴费工资批量调整</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="checkUnitsInsureStateStub.js"></script>
<script type="text/javascript" src="contrBaseAdjBathApply.js"></script>
</head>
<body>
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/fundcollection/contrbaseadjapply/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	  <odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
		<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="350"/>

			</tr>
			<tr>
				<td colspan="2">						
					<table>
						<tr>
							<odin:dateEdit property="begin" label="起止年月" format="Ym" size="10"  onchange="setAae003()"/>
							<td nowrap>--</td>
							<odin:dateEdit property="end" format="Ym"  readonly="true" onchange="setEnd()"/>
						</tr>
					</table>
				</td>
				<odin:textEdit property="eac084" label="缴费基数调整" required="true" onchange="setEac084()"></odin:textEdit>
			</tr>
			<tr>
				<odin:select property="aab033" label="征收方式" codeType="AAB033" value="2" required="true" onchange="getEaa035()"/>
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035" value="1" editor="false" readonly="true"/>
			</tr>
			<tr>
				<odin:select property="eaz133" label="汇总结算方式" codeType="EAZ133"  editor="false" readonly="false" required="true"/>
								<td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="checkFlag" onclick="changeFlag2()" /></td>
	</tr>
		
					<tr>
		<td>
				<td>
			<odin:checkbox property="checkednew" label="&nbsp;调整当前缴费基数" onclick="changeFlag1()" disabled="true"/>
			</td>
				<td>
					<odin:checkbox property="checked" label="&nbsp;调整历史缴费基数记录" onclick="changeFlag()" disabled="true"/>
			</td>
				</tr>

				<odin:hidden property="eae013" />
				<odin:hidden property="eac156" />
					<odin:hidden property="aaz001_" />
						<odin:hidden property="aab001_" />
							<odin:hidden property="aab004_" />
		
		</table>
</odin:groupBox>	
     </td>
  </tr>
   <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
        </tr>         
  <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

		<odin:gridSelectColJs name="aaz289" codeType="aaz289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:editgrid property="ab02" applyTo="div_ab02" title="单位险种信息" width="784" height="200"
			autoFill="true" forceNoScroll="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="ezd001"/>
				<odin:gridDataCol name="aaz289"/>
				<odin:gridDataCol name="aab033" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" width="25" dataIndex="check" gridName="ab02"
					editor="checkbox" edited="true" />
				<odin:gridColumn id="yes" header="险种类型" width="100"
					dataIndex="aae140" codeType="AAE140" editor="select" edited="false" />
					<odin:gridColumn id="yes" header="特殊标记" width="100"
					dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
					  <odin:gridColumn   header="征缴费率" width="320" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
				<odin:gridColumn header="征收方式" width="80" dataIndex="aab033" hidden="true"
					codeType="AAB033" editor="select" edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
			{
		        data:[]
		    }
</odin:gridJsonData>
</odin:editgrid>
		
<odin:gridSelectColJs name="eac066" codeType="EAC066"></odin:gridSelectColJs>
<odin:editgrid property="ac01" title="人员信息" width="784" height="200"
			autoFill="false" forceNoScroll="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>  
		<odin:gridDataCol name="num" />
      	<odin:gridDataCol name="aac001"/>  
      	<odin:gridDataCol name="aac003"/>  
      	<odin:gridDataCol name="eac066"/>
      	<odin:gridDataCol name="aic020"/>   	  
	  <odin:gridDataCol name="aae135"/> 
	   <odin:gridDataCol name="error" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				 <odin:gridColumn header="selectall" gridName="ac01"  width="30" dataIndex="check"  hidden="false" editor="checkbox" edited="true"/>
	  		<odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
	  		<odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="false" hidden="true"/>
			 <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  			<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  			<odin:gridColumn id="yes" header="参保身份" width="100" dataIndex="eac066" codeType="EAC066" editor="select" edited="false" />
			<odin:gridColumn header="缴费基数调整"  width="100"  dataIndex="aic020" edited="true" editor="number"  />
			 <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="300"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>


<odin:editgrid property="time" title="调整时间" width="784" height="200"
			autoFill="true" forceNoScroll="false" topBarId="myToolBar">
			<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>    	  
	  <odin:gridDataCol name="aae135" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				 <odin:gridColumn header="selectall" gridName="time"  width="5" dataIndex="check"  hidden="false" edited="true" editor="checkbox" />
			<odin:gridColumn header="应缴年月"  width="50"  dataIndex="aae003" edited="false" editor="number"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>


</odin:form> 
<script>
	Ext.onReady(function(){
	   time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

