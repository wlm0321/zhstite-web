<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年度缴费基数申报</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ContrBaseSubmit.js"></script>
<script type="text/javascript" src="getBaseByAaz001Stub.js"></script>
<script type="text/javascript" src="getMinBaseStub.js"></script>
<script type="text/javascript" src="getSubmitBaseStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/contrbasesubmit/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text=""/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar  text="申报查询" handler="getsubmitbase"/>
		<odin:buttonForToolBar  text="检索人员(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<odin:groupBox title="单位基本信息"> 
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
		</table>
	</odin:groupBox>	
	
	<odin:groupBox title="缴费工资信息">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			<tr>
				<odin:textEdit property="aae012" label="申报年度" required="true"/>      
                <td width="30" ><odin:button text="按基数下限生成" handler="createbybase" /></td>
                <odin:textEdit property="scale" label="递增比例" />
                <td width="30" ><odin:button text="按递增比例生成" handler="createbyscale" /></td>
            </tr>
            <tr>
            	<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/>
						</td>
					</tr>
				</table>
				</td>
			</tr>          
		</table>
	</odin:groupBox>   
	
	<odin:editgrid property="grid" title="缴费工资信息" width="784" height="300">
		<odin:gridDataModel>
			<odin:gridDataCol name="check"  />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aac001" />
  			<odin:gridDataCol name="eac001" />   
  			<odin:gridDataCol name="aac003" />
  			<odin:gridDataCol name="aae135" />
  			<odin:gridDataCol name="aae180" />
  			<odin:gridDataCol name="aac040" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn width="10" header="选择" dataIndex="check" editor="checkbox" />
  			<odin:gridColumn header="保险明细ID" hidden="true" dataIndex="aaz157" />
  			<odin:gridColumn header="人员ID" hidden="true" dataIndex="aac001" />
  			<odin:gridColumn header="社保编码" dataIndex="eac001" />
  			<odin:gridColumn header="姓名"  dataIndex="aac003" />
  			<odin:gridColumn header="身份证号" dataIndex="aae135" />
  			<odin:gridColumn header="原缴费基数" dataIndex="aae180" />
  			<odin:gridColumn header="申报基数" dataIndex="aac040" editor="number" edited="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid>
</odin:form>
</odin:base>
</body>
</html>

