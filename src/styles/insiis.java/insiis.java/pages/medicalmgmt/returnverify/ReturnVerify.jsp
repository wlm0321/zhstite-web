<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
 <odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ReturnVerify.js"></script>
<script type="text/javascript" src="getApplyInfoStub.js"></script>
</head>
<body>
<odin:base>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getApplyInfo1" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/returnverify/SaveAction.do?method=save" method="post">
<table width="98%">
			<tr>
				<td><odin:groupBox title="查询条件">
					<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<tr>
							<tags:BasicPeopleInfoSimple />
							<odin:textEdit property="aac003" label="姓名" size="20"/>
							<odin:textEdit property="aae135" label="身份证号" size="20"/>							
						</tr>
						<tr>
							<odin:select property="akb020" codeType="AKB020" label="医疗机构" size="21"/>
							<td colspan="2">
							<table>
								<tr>
									<odin:dateEdit property="ake010_str" label="结算时间段" size="9" />
									<td nowrap>—</td>
									<odin:dateEdit property="ake010_end" size="9" />
								</tr>
							</table>
							</td>
							<odin:select property="aae016" label="复核状态" required="true" codeType="AAE016" width="130"/>
							<odin:hidden property="biaoji"/>
						</tr>
						<tr>
							<odin:textEdit property="aaz216" label="结算流水号" size="24"/>
							<odin:textEdit property="akc190" label="住院号" size="20"/> 
							<td align="center"><odin:button text="查询(<U>Q</U>)" handler ="getApplyInfo1"/></td>
						</tr>
					</table>
				</odin:groupBox></td>
			</tr>
		</table>
		
		<odin:gridSelectColJs name="aae016" codeType="AAE016"/>
		<odin:gridSelectColJs name="eaz040" codeType="EAZ040"/>
		<odin:gridSelectColJs name="akc021" codeType="AKC021"/>
		<odin:editgrid property="kc24List" width="768" height="260"
			autoFill="false" title="住院结算信息">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="aae016" />	
				<odin:gridDataCol name="eaz040" />			
				<odin:gridDataCol name="eac001" />
				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="aaz107" />
				<odin:gridDataCol name="aaz216" />
				<odin:gridDataCol name="aac003" />
				<odin:gridDataCol name="akc021" />
				<odin:gridDataCol name="aae044" />
				<odin:gridDataCol name="akc190" />
				<odin:gridDataCol name="ake023" />
				<odin:gridDataCol name="aae030" />
				<odin:gridDataCol name="aae031" />
				<odin:gridDataCol name="akc196" />
				<odin:gridDataCol name="ake020" />
				<odin:gridDataCol name="akc264" type="float" />
				<odin:gridDataCol name="akc228" type="float" />
				<odin:gridDataCol name="ake039" type="float" />
				<odin:gridDataCol name="ake029" type="float"/>
				<odin:gridDataCol name="ake035" type="float"/>
				<odin:gridDataCol name="akb067" type="float"/>
				<odin:gridDataCol name="elc007" isLast="true" type="float" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"  width="50" dataIndex="check" gridName="kc24List" header="selectall" editor="checkbox" edited="true"/>
				<odin:gridColumn header="复核状态" editor="select" edited="false" codeType="AAE016" dataIndex="aae016" width="80" />
				<odin:gridColumn header="出院退费原因" editor="select" edited="false" codeType="EAZ040" dataIndex="eaz040" width="150" />
				<odin:gridColumn header="社保编号"  dataIndex="eac001" width="60" />
				<odin:gridColumn hidden="true" dataIndex="aac001"/>
				<odin:gridColumn hidden="true" dataIndex="aaz107"/>
				<odin:gridColumn hidden="true" dataIndex="aaz216"/>
				<odin:gridColumn header="姓名" dataIndex="aac003" width="60" />
				<odin:gridColumn header="医疗人员类型" codeType="AKC021" editor="select" edited="false" dataIndex="akc021" width="90" />
				<odin:gridColumn header="就诊医院" dataIndex="aae044" width="120" />
				<odin:gridColumn header="住院号" dataIndex="akc190" width="60" />
				<odin:gridColumn header="科室" dataIndex="ake023" width="60" />
				<odin:gridColumn header="入院时间" dataIndex="aae030" width="60" />
				<odin:gridColumn header="出院时间" dataIndex="aae031" width="60" />
				<odin:gridColumn header="疾病名称" dataIndex="aka121" width="60" />
				<odin:gridColumn header="床位号" dataIndex="ake020" width="60" />
				<odin:gridColumn header="总费用" dataIndex="akc264" width="60" />
				<odin:gridColumn header="自付费用" dataIndex="akc228" width="60" />
				<odin:gridColumn header="统筹支付" dataIndex="ake039" width="60" />
				<odin:gridColumn header="大病支付" dataIndex="ake029" width="60" />
				<odin:gridColumn header="补助支付" dataIndex="ake035" width="60" />
				<odin:gridColumn header="现金支付" dataIndex="akb067" width="60" />
				<odin:gridColumn header="报销金额" dataIndex="elc007" width="60"
					isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>   
    <td width="40"></td> 
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="复核通过" handler ="save" /></td>
    <td width="40"><odin:button property="shbtg" text="复核不通过" handler ="update" /></td>
   </tr>
</table> 		
</odin:form>
<script>
	Ext.onReady(function(){
    	odin.setSelectValue("aae016","0");	
	});
</script>
</odin:base>
</body>
</html>

