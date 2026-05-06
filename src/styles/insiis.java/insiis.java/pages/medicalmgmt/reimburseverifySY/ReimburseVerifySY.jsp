<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保报销初审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar  />
	<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
<br/>
<br/>
<script type="text/javascript" src="ReimburseVerifySY.js"></script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseverifySY/SaveAction.do?method=save" method="post">
<odin:hidden property="eae020"/>
<odin:hidden property="aaz216"/>
<odin:hidden property="aaz218"/>
<odin:hidden property="aaz217"/>
<odin:hidden property="flag"/>
<odin:hidden   property="eaz003"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" />
			 <odin:textEdit property="aae135" label="身份证" />
			 <odin:hidden property="biaoji"/>
			 <odin:hidden property="aac001"/>
		   </tr> 
		   <tr>	
		    <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102='53' " value="53" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="9"  />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="9"  />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		   <tr>
		    <odin:select property="eaz002" codeType="eaz002" label="审核状态" filter=" aaa102 in('0','1','3')" width="145"/>
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="eaz004_str" label="审核时间段" size="9"  />
						<td nowrap>—</td>
						<odin:dateEdit property="eaz004_end" size="9"  />
					</tr>		
				</table>
			</td>	     		
			</tr>
		    <tr>    
		    <odin:textEdit property="aae011id" label="经办人工号"/> 
			<odin:textEdit property="eaz003id" label="审核人工号"/>					
			<td colspan="1">
			</td>
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
 
	<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 	           
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:editgrid property="kc01grid" autoFill="false" title="已受理信息" rowDbClick="doDbClick" 
	url="/common/pageQueryAction.do?method=query" pageSize="15" width="768" height="320" >
<odin:gridJsonDataModel>
 	<odin:gridDataCol name="check"/>
	<odin:gridDataCol name="ekc001" />
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="akc264" />
  	<odin:gridDataCol name="aka130" />
  	<odin:gridDataCol name="ekz001" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="aac003" />
  	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="aac004" />
	<odin:gridDataCol name="aae036" />
	<odin:gridDataCol name="aae004" />
	<odin:gridDataCol name="aae005" />
	<odin:gridDataCol name="aae006" />
	<odin:gridDataCol name="aae007" />
	<odin:gridDataCol name="ake020" />
	<odin:gridDataCol name="ake021" />
	<odin:gridDataCol name="ake022" />
	<odin:gridDataCol name="ake023" />
	<odin:gridDataCol name="ake024" />
	<odin:gridDataCol name="ake025" />
	<odin:gridDataCol name="ake026" />
	<odin:gridDataCol name="ake027" />
	<odin:gridDataCol name="eke100" />
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="xgxx" />
	<odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
	<odin:gridRowNumColumn />
	<odin:gridColumn header="选择" width="50"   header="selectall"  gridName="kc01grid"  dataIndex="check"  editor="checkbox" edited="true"/>
	<odin:gridColumn header="受理编号" dataIndex="ekc001" width="100"/>
	<odin:gridColumn header="社保编号" dataIndex="eac001" width="80"/>
	<odin:gridColumn header="人员ID" dataIndex="aac001" width="80" hidden="true" />
	<odin:gridColumn header="生效时间" dataIndex="aae030" width="80"/>
	<odin:gridColumn header="失效时间" dataIndex="aae031" width="80"  />
	<odin:gridColumn header="总金额" dataIndex="akc264" width="60" edited="false" />
	<odin:gridColumn header="报销类型" dataIndex="aka130" width="60" editor="select" edited="false" codeType="AKA130" />
	<odin:gridColumn header="意外伤害" dataIndex="ekz001" width="60" edited="false" />
	<odin:gridColumn header="就诊医院" dataIndex="aae044" width="120"/>
	<odin:gridColumn header="就诊医院ID" dataIndex="aaz107" hidden="true" />
	<odin:gridColumn header="姓名" dataIndex="aac003" width="60"/>
	<odin:gridColumn header="身份证" dataIndex="aae135" width="150"/>
	<odin:gridColumn header="性别" dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="34"/>
	<odin:gridColumn header="经办时间" dataIndex="aae036" width="80"/>
	<odin:gridColumn header="申请人" dataIndex="aae004" width="80" />
	<odin:gridColumn header="申请人与参保人关系" dataIndex="aae005" width="80" />
	<odin:gridColumn header="联系电话" dataIndex="aae006" width="80" />
	<odin:gridColumn header="联系信息" dataIndex="aae007" width="80" />
	<odin:gridColumn header="医疗费用申请单据" dataIndex="ake020" width="80" />
	<odin:gridColumn header="费用汇总清单" dataIndex="ake021" width="80" />
	<odin:gridColumn header="病例及出院小结" dataIndex="ake022" width="80" />
	<odin:gridColumn header="医疗检查报告" dataIndex="ake023" width="80" />
	<odin:gridColumn header="其他证明材料" dataIndex="ake024" width="80" />
	<odin:gridColumn header="申请人身份证明" dataIndex="ake025" width="80" />
	<odin:gridColumn header="授权转账卡折复印件" dataIndex="ake026" width="80" />
	<odin:gridColumn header="其他材料" dataIndex="ake027" width="80"  />
	<odin:gridColumn header="支付方式" dataIndex="aae145" width="80" hidden="true" />
	<odin:gridColumn header="银行账号ID" dataIndex="eke100" hidden="true" width="80" />
	<odin:gridColumn header="银行账号信息" dataIndex="xgxx" hidden="true" width="80" />
	<odin:gridColumn header="备注" dataIndex="aae013" width="80" isLast="true" />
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
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
	});
</script>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("eaz002","0");	
	});
</script>
</odin:base>
</body>
</html>

