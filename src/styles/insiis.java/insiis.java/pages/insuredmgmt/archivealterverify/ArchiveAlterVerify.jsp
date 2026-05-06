<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="100%">
  <tr>
	<td>
		<div id="div_grid1"></div>
    </td>
     <td margin="0" valign="top" align="left" width="100%">
       <table align="left" cellpadding="0" cellspacing="0" width="100%">
		<tr>
		 <td margin="0" valign="top"  width="100%">
			<odin:groupBox title="人员基本信息">
				<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />
				   <tr>
				     <odin:textEdit property="a1" label="社保编码" size="10" disabled="true"/>  
					 <odin:textEdit property="a2" label="姓名" size="10" disabled="true"/>
					 <odin:select property="a3" label="性别" size="10" data="['0', '男'],['1', '女']" disabled="true" width="144"/>
				   </tr>			   
				   <tr>
				     <odin:dateEdit property="a4" label="出生日期" size="10" disabled="true"/>
				     <odin:textEdit  property="a5" label="证件号码"  size="" colspan="3" disabled="true"/>  
				   </tr>
				   <tr>
				     <odin:dateEdit property="a7" label="参加工作日期" disabled="true" size="10"/>  
					 <odin:select property="a8" label="民族" data="['01', '汉族'],['02', '蒙古族'],['03', '回族'],['04', '藏族']" size="10" disabled="true"/>
					 <odin:select property="a9" label="文化程度" disabled="true" data="['11', '博士'],['12', '硕士'],['21', '大学'],['31', '大专']" size="10" disabled="true"/> 
				   </tr>	
				   <tr>
				     <odin:select property="a10" label="乡镇街道" data="['1', '廿三里街道'],['2', '宾王路']" disabled="true" size="10"/>  
					 <odin:select property="a11" label="社区或村" data="['1', '新华社区'],['2', '义乌赤塘新村']" disabled="true" size="10"/>
					 <odin:select property="a12" label="登记原因" data="['0001', '职工新增'],['0002', '职工异地转入'],['0003', '供养新增'],['0004', '土保新增']" disabled="true" size="10"/> 
				   </tr>
				   <tr>
				     <odin:select property="a13" label="户口性质" data="['1', '本市非农户口'],['2', '本市农业户口'],['3', '本省非农户口']" disabled="true" size="10"/>  
					 <odin:textEdit property="a14" label="户口所在地" size="10" disabled="true"/>
					 <odin:select property="a15" label="用工性质" disabled="true" data="['1', '原固定职工'],['2', '城镇合同制职工'],['3', '农民合同制工人'],['4', '临时工']" size="10"/> 
				   </tr>	
				   <tr>
				     <odin:select property="a16" label="个人身份"  disabled="true" data="['1', '工人'],['11', '老农保']" size="10"/>  
					 <odin:select property="a17" label="行政职务" disabled="false" data="['030', '部长级'],['033', '相当部长级']" size="10"/>
					 <odin:select property="a18" label="工人技术等级" data="['1', '初级工'],['2', '中级工']" size="10" disabled="true"/> 
				   </tr>
				   <tr>
				     <odin:select property="a19" label="专业技术职务" data="['1', '正高级技术职务'],['2', '副高级技术职务']" disabled="true" size="10"/>  
					 <odin:textEdit property="a20" label="联系电话" disabled="true" size="10"/>
					 <odin:textEdit property="a21" label="手机" disabled="true" size="10"/> 
				   </tr>	
				   <tr>
				     <odin:textEdit property="a22" label="Email"  disabled="true" size="10"/>  
					 <odin:textEdit property="a23" label="邮政编码" disabled="true" size="10"/> 
					 <td><odin:checkbox property="a24" label="独生子女" disabled="true"/></td>
				   </tr>	
				   <tr> 
					 <odin:textEdit property="a25" label="地址" size="" disabled="true" colspan="6"/>
				   </tr>
				   <tr>
					 <odin:textEdit property="a26" label="档案备注" size="" disabled="true" colspan="6"/>
				   </tr>	   		   
				</table>
			</odin:groupBox>
	        <odin:groupBox title="附加信息">
				<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />
				   <tr>
				     <odin:select property="a28"  label="医保类型" data="['10', '不参加'],['11', '在职公务员'],['12', '在职非公务员']" disabled="true" size="10"/>  
					 <odin:select property="a29"  label="特殊工种" data="['0', '非特殊工种'],['1', '井下'],['2', '有毒']" size="10" disabled="true"/>
					 <odin:dateEdit property="a30" label="特殊工种月数" size="10" disabled="true"/>
				   </tr>	
				   <tr>
				     <odin:select property="a31"  label="折算年限" data="['00', '职工登记'],['01', '职工新增']" size="10" disabled="true"/>  
					 <odin:select property="a32"  label="军转级别" data="['0001', '职工新增'],['0002', '职工异地转入'],['0003', '供养新增']" size="10" disabled="true"/>
					 <odin:dateEdit property="a33" label="军龄" size="10" disabled="true"/>
				   </tr>
				   <tr>
				     <odin:select property="a34"  label="特殊类型" data="['01', '正常人员'],['02', '养老、医保不随单位缴费']" disabled="true" size="10"/>  
					 <odin:select property="a35"  label="荣誉级别" data="['0', '无'],['1', '建国前老工人'],['2', '国家劳模']" disabled="true" size="10"/>
					 <odin:dateEdit property="a36" label="荣誉时间" size="10" disabled="true"/>
				   </tr>			   			   		   
				   <tr>
					 <odin:textEdit property="a37" label="缓退年龄" size="10" disabled="true"/> 
				   </tr>   		   
				</table>
			</odin:groupBox>	
				<tr>
				    <td>
						<table border="0" id="myform"  width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						    <td width="580"></td>
						    <td width="60" ><odin:button text="&nbsp操作日志&nbsp" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp审核&nbsp" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
						   </tr>
						</table>     
				    </td>
				</tr>				
			</table>		
	    </td>
	</tr>

</table>



<odin:gridWithCheckBox property="grid1" title="人员信息" applyTo="div_grid1" width="160" height="536">
			<odin:gridDataModel>
			  <!--odin:gridDataCol name="checkflag" />   -->  
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <!--  odin:gridColumn  id="yes" header="审核" width="20" dataIndex="checkflag" />-->
			  <odin:gridColumn  header="社保编码" width="80" dataIndex="eac012" />
			  <odin:gridColumn  header="姓名" width="80" dataIndex="aac003" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			        ['001','张三'],
			        ['002','李四'],
			        ['003','王五'],
			        ['004','张三丰'],
			        ['005','乔丰'],
			        ['006','段玉'],
			        ['007','虚竹'],
			        ['008','西门吹雪'],
			        ['009','小李飞刀']
			</odin:griddata>		
</odin:gridWithCheckBox>

</odin:base>
</body>
</html>

