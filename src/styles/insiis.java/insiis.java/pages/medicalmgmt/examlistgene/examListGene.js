	
	
	
	function aae001Change(){
		var aae001 = document.all.aae001.value;
    	if(aae001.length != 8){
    		odin.alert("请输入正确生成年度！例如：20202021"); 
    		document.all.aae001.value = "";
    		return;
    	}
	}
	
	function doGene(){
		var aae001 = document.all.aae001.value;
		if(aae001==null || aae001==""){
			odin.alert("请先输入“生成年度”！");
			return;
		}
		if(!confirm("是否进行“生成”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		odin.submit(document.ExamListGeneForm, doGeneSucc, doGeneFail);
	}
	
	function doGeneSucc(response){
		alert("结算完成！");
		odin.reset();
	}
	
	function doGeneFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	

