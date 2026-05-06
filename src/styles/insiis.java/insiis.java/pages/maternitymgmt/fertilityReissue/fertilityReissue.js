var aac001;

function save(){
  if(document.all.aac001.value==null||document.all.aac001.value==""){
		alert("未选定相关人员信息，请输入社保编码，查询人员基本信息");
		return;
    }
	      
  		var aae145=document.all.aae145.value;
		
		if(aae145=='21'){
			if(!document.all.aae133.value){
				alert("领取人姓名不为空");
				return;
			}
			if(!document.all.eae021.value){
				alert("与参保人关系不为空");
				return;
			}
			if(!document.all.aae136.value){
				alert("证件号码不为空");
				return;
			}
			if(!document.all.aae010.value){
				alert("银行帐号不为空");
				return;
			}
			if(!document.all.aae010.value){
				alert("开户银行不为空");
				return;
			}
			if(!document.all.aae009.value){
				alert("开户名不为空");
				return;
			}
			}	
    	
    	var aac001 = document.all.aac001.value;
    	odin.getGridJsonData("benefitList2");
   
		odin.submit(fertilityReissueForm3,doSaveSuccess,doSaveFail); 
    

}

	function doSaveSuccess(response){
		alert("保存成功");
		var aaz002 = response.data;
		document.all.aaz002.value=aaz002;
	}
		function doSaveFail(){
		alert("保存失败");
	}
	
function doSelect(record){
        aac001=record.aac001;
		document.all.aac001.value=record.aac001;
		document.all.aac003.value=record.aac003;
		document.all.aae135.value=record.aae135;
		getTxxx(record.aac001,getTxxxSucc,null);
}

function getTxxxSucc(response){
var eaz047=response.data;
if(eaz047==null||eaz047==''){
alert("该人员不存在生育待遇发放信息！");
odin.reset();
}else{
document.all.eaz047.value=eaz047;
getgrid1();

setbenefitList(aac001);
}
    
}

function queding(){
		var gridItemStore=Ext.getCmp("grid1").store;
		var flag=0;
		for(var i=0;i<gridItemStore.data.length;i++){	
			var aa=gridItemStore.data.itemAt(i);
				if(aa.get('check')==true){
					flag+=1;
					if(flag>1){
						alert("一次只能选一条信息");
						return ;
					}
					document.all.eac046s.value=aa.get("eac046");
					document.all.aaz159.value=aa.get("aaz159");
					document.all.aaz001.value=aa.get("aaz001");
						
				}				
				}
	}

function tosum(){
        var sum=0;
		var gridItemStore=Ext.getCmp("benefitList2").store;
		for(var i=0;i<gridItemStore.data.length;i++){	
		   sum=parseInt(sum)+parseInt(gridItemStore.data.itemAt(i).get("benefit"));
		}
        document.all.eac046.value=sum;
}

function gfile(e){
	var aa=odin.ext.getCmp('benefitList2').store.data.itemAt(e-1); 


}

function getBankAccount()
		{
			odin.confirm("确定将报销费用发给个人账号？",doOther,"提示");	
			
		}
		function doOther()
		{
			var aae136=document.all.aae136.value;
			if(aae136==''||aae136==null)
			{
				alert("请先确定领取人身份证！");
				return;
			}
			else
			{
				//获取绑定银行账号
				getBankAcc(aae136,getBankAccSucc,null);
			}
			
		}

function getBankAccSucc(response)
	{
		if(response.data.aae008==''||response.data.aae010==null)
		{
			alert("无绑定账号!");
		}
		else
		{
			odin.setSelectValue('aae008',response.data.aae008);
			document.all.aae010.value=response.data.aae010;
			document.all.aae009.value=response.data.aae009;
			document.all.eaz049.value=response.data.eaz049;
		}
	}


	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
	    		return;
	    	}
			getBankAccountInfo(aaz001,getInfoSucc,null);  
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
}

function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
function getgrid1(){
		var sql="select mc02.*,ab01.aab001,ab01.aab019,ae10.aab004,(select nvl(aae019,0) from ac83 where eaz047=a.eaz047 and aaa036='400001') syjt,(select nvl(aae019,0) from ac83 where eaz047=a.eaz047 and aaa036='400002') syylf,(select nvl(aae019,0) from ac83 where eaz047=a.eaz047 and aaa036='400003') jhsyssf,(select nvl(aae019,0) from ac83 where eaz047=a.eaz047 and aaa036='400004') syylf2 from mc02 mc02,ab01 ab01,ae10 ae10,ac82 a where mc02.aaz001=ab01.aaz001 and mc02.aaz001=ae10.aaz001 and mc02.aaz001=a.aaz001 and mc02.aac001=a.aac001 and a.eae003=40 and mc02.eac046=a.eac046";
		sql+=" and mc02.aac001="+aac001;
		odin.alert(sql);
		odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});

}
function add(){
    	odin.addGridRowData('benefitList2',{aaa036:'',aaa036Name:'',benefit:''});  
    	canSave=false; 
    } 


  /////////////////////减少一行工资档案////////////////////////////////////////
    function deletegrid(){
    	var grid=Ext.getCmp('benefitList2').store;
		var records = grid.data.length;
		var count = records;
		if(count>=1){
			if(grid.data.itemAt(count-1).get('aaa036Name')!=""||grid.data.itemAt(count-1).get('benefit')!=""||
			grid.data.itemAt(count-1).get('aae042')!=""||grid.data.itemAt(count-1).get('aae180')!=""){
				odin.confirm('是否删除最后一行？',showResult2,'提示');
			}else{
				showResult2("ok");
			}
		}
    }  
    
        showResult2 = function(btn){
		if(btn=="ok"){     
	    	var grid=Ext.getCmp('benefitList2').store;
			var records = grid.data.length;
			var count = records;
			grid.remove(grid.data.itemAt(count-1));	
		}         
	}
    
    



function setbenefitList(){
		var sql="select (select aaa037 from aa17 where aaa036=b.aaa036) aaa037,b.aae019,b.aaa036,b.eac064 from ac82 a,ac83 b where  a.eaz047=b.eaz047 and a.eae003=40 and a.aac001="+aac001;
		odin.loadPageGridWithQueryParams("benefitList",{querySQL:sql,sqlType:"SQL"});
	}
	
	
   ////////////////////清屏////////////////////////////
    function clear(){
    	odin.reset();
    }

